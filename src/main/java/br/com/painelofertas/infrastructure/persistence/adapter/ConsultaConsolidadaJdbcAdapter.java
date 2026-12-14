package br.com.painelofertas.infrastructure.persistence.adapter;

import br.com.painelofertas.application.port.ConsultaConsolidadaPort;
import br.com.painelofertas.domain.comum.Periodo;
import br.com.painelofertas.domain.painel.DadosConsolidados;
import br.com.painelofertas.infrastructure.persistence.mapper.CompetenciaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Agregações do painel feitas em SQL sobre ofertas, cotas e movimentos de fila. */
@Component
@RequiredArgsConstructor
public class ConsultaConsolidadaJdbcAdapter implements ConsultaConsolidadaPort {

    private static final String FILTRO_COTA_GERES = " and c.geres_id = :geresId";
    private static final String FILTRO_MOVIMENTO_GERES = " and m.geres_id = :geresId";
    private static final String FILTRO_OFERTA_ITEM = " and o.item_id = :itemId";
    private static final String FILTRO_MOVIMENTO_ITEM = " and m.item_id = :itemId";

    private static final String SOMA_OFERTA = """
            select o.item_id, sum(c.vagas_ofertadas) ofertadas, sum(c.vagas_ocupadas) ocupadas,
                   sum(c.faltas) faltas, sum(c.atendimentos_realizados) realizados
              from oferta_vagas o join cota_geres c on c.oferta_id = o.id
             where o.competencia between :inicio and :fim""";

    private static final String SOMA_MOVIMENTO = """
            select m.item_id, sum(m.entradas) entradas, sum(m.saidas) saidas,
                   sum(case when m.competencia = :fim then m.fila_atual else 0 end) fila
              from movimento_fila m
             where m.competencia between :inicio and :fim""";

    private final NamedParameterJdbcTemplate jdbc;

    @Override
    public Map<Long, DadosConsolidados> consolidarPorItem(Periodo periodo, Long geresId) {
        return consolidar(periodo, geresId, null);
    }

    @Override
    public DadosConsolidados consolidarItem(Long itemId, Periodo periodo, Long geresId) {
        return consolidar(periodo, geresId, itemId)
                .getOrDefault(itemId, DadosConsolidados.vazio(periodo.quantidadeMeses()));
    }

    @Override
    public List<DemandaGeres> listaPorGeres(Long itemId, Periodo periodo, Long geresId) {
        String sql = """
                select m.geres_id, sum(m.entradas) entradas, sum(m.saidas) saidas,
                       sum(case when m.competencia = :fim then m.fila_atual else 0 end) fila
                  from movimento_fila m
                 where m.competencia between :inicio and :fim""" + FILTRO_MOVIMENTO_ITEM
                + filtroGeres(geresId, FILTRO_MOVIMENTO_GERES) + " group by m.geres_id order by fila desc";
        return jdbc.query(sql, parametros(periodo, geresId, itemId), (rs, linha) -> new DemandaGeres(
                rs.getLong("geres_id"), rs.getLong("fila"), rs.getLong("entradas"), rs.getLong("saidas")));
    }

    @Override
    public List<OfertaUnidade> ofertaPorUnidade(Long itemId, Periodo periodo, Long geresId) {
        String sql = """
                select o.unidade_id, sum(c.vagas_ofertadas) ofertadas, sum(c.vagas_ocupadas) ocupadas
                  from oferta_vagas o join cota_geres c on c.oferta_id = o.id
                 where o.competencia between :inicio and :fim""" + FILTRO_OFERTA_ITEM
                + filtroGeres(geresId, FILTRO_COTA_GERES) + " group by o.unidade_id order by ofertadas desc";
        return jdbc.query(sql, parametros(periodo, geresId, itemId), (rs, linha) -> new OfertaUnidade(
                rs.getLong("unidade_id"), rs.getLong("ofertadas"), rs.getLong("ocupadas")));
    }

    @Override
    public List<OfertaGeres> ofertaPorGeres(Long itemId, Periodo periodo, Long geresId) {
        String sql = """
                select c.geres_id, sum(c.vagas_ofertadas) ofertadas, sum(c.vagas_ocupadas) ocupadas
                  from oferta_vagas o join cota_geres c on c.oferta_id = o.id
                 where o.competencia between :inicio and :fim""" + FILTRO_OFERTA_ITEM
                + filtroGeres(geresId, FILTRO_COTA_GERES) + " group by c.geres_id order by ofertadas desc";
        return jdbc.query(sql, parametros(periodo, geresId, itemId), (rs, linha) -> new OfertaGeres(
                rs.getLong("geres_id"), rs.getLong("ofertadas"), rs.getLong("ocupadas")));
    }

    @Override
    public List<PontoSerie> serieMensal(Long itemId, Periodo periodo, Long geresId) {
        MapSqlParameterSource parametros = parametros(periodo, geresId, itemId);
        Map<YearMonth, long[]> oferta = new HashMap<>();
        jdbc.query("""
                select o.competencia, sum(c.vagas_ofertadas) ofertadas, sum(c.vagas_ocupadas) ocupadas
                  from oferta_vagas o join cota_geres c on c.oferta_id = o.id
                 where o.competencia between :inicio and :fim""" + FILTRO_OFERTA_ITEM
                + filtroGeres(geresId, FILTRO_COTA_GERES) + " group by o.competencia", parametros, rs -> {
            oferta.put(competencia(rs), new long[]{rs.getLong("ofertadas"), rs.getLong("ocupadas")});
        });
        Map<YearMonth, long[]> fila = new HashMap<>();
        jdbc.query("""
                select m.competencia, sum(m.entradas) entradas, sum(m.saidas) saidas, sum(m.fila_atual) fila
                  from movimento_fila m
                 where m.competencia between :inicio and :fim""" + FILTRO_MOVIMENTO_ITEM
                + filtroGeres(geresId, FILTRO_MOVIMENTO_GERES) + " group by m.competencia", parametros, rs -> {
            fila.put(competencia(rs), new long[]{rs.getLong("entradas"), rs.getLong("saidas"), rs.getLong("fila")});
        });
        return periodo.competencias().stream().map(mes -> {
            long[] o = oferta.getOrDefault(mes, new long[2]);
            long[] f = fila.getOrDefault(mes, new long[3]);
            return new PontoSerie(mes, o[0], o[1], f[0], f[1], f[2]);
        }).toList();
    }

    @Override
    public List<YearMonth> competenciasComDados() {
        return jdbc.query("""
                select competencia from oferta_vagas
                union
                select competencia from movimento_fila
                order by competencia desc""", new MapSqlParameterSource(), (rs, linha) -> competencia(rs));
    }

    private Map<Long, DadosConsolidados> consolidar(Periodo periodo, Long geresId, Long itemId) {
        MapSqlParameterSource parametros = parametros(periodo, geresId, itemId);
        Map<Long, long[]> oferta = new LinkedHashMap<>();
        jdbc.query(SOMA_OFERTA + filtroItem(itemId, FILTRO_OFERTA_ITEM) + filtroGeres(geresId, FILTRO_COTA_GERES)
                + " group by o.item_id", parametros, rs -> {
            oferta.put(rs.getLong("item_id"), new long[]{rs.getLong("ofertadas"), rs.getLong("ocupadas"),
                    rs.getLong("faltas"), rs.getLong("realizados")});
        });
        Map<Long, long[]> movimento = new LinkedHashMap<>();
        jdbc.query(SOMA_MOVIMENTO + filtroItem(itemId, FILTRO_MOVIMENTO_ITEM)
                + filtroGeres(geresId, FILTRO_MOVIMENTO_GERES) + " group by m.item_id", parametros, rs -> {
            movimento.put(rs.getLong("item_id"),
                    new long[]{rs.getLong("entradas"), rs.getLong("saidas"), rs.getLong("fila")});
        });

        int meses = periodo.quantidadeMeses();
        Map<Long, DadosConsolidados> resultado = new LinkedHashMap<>();
        oferta.keySet().forEach(id -> resultado.put(id, null));
        movimento.keySet().forEach(id -> resultado.put(id, null));
        resultado.replaceAll((id, vazio) -> {
            long[] o = oferta.getOrDefault(id, new long[4]);
            long[] m = movimento.getOrDefault(id, new long[3]);
            return new DadosConsolidados(meses, o[0], o[1], o[2], o[3], m[0], m[1], m[2]);
        });
        return resultado;
    }

    private static MapSqlParameterSource parametros(Periodo periodo, Long geresId, Long itemId) {
        return new MapSqlParameterSource()
                .addValue("inicio", CompetenciaMapper.paraData(periodo.inicio()))
                .addValue("fim", CompetenciaMapper.paraData(periodo.fim()))
                .addValue("geresId", geresId)
                .addValue("itemId", itemId);
    }

    private static String filtroGeres(Long geresId, String filtro) {
        return geresId == null ? "" : filtro;
    }

    private static String filtroItem(Long itemId, String filtro) {
        return itemId == null ? "" : filtro;
    }

    private static YearMonth competencia(ResultSet rs) throws SQLException {
        return CompetenciaMapper.paraCompetencia(rs.getDate("competencia").toLocalDate());
    }
}
