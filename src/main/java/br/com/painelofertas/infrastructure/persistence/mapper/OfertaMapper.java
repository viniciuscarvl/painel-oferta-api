package br.com.painelofertas.infrastructure.persistence.mapper;

import br.com.painelofertas.domain.fila.MovimentoFila;
import br.com.painelofertas.domain.oferta.CotaGeres;
import br.com.painelofertas.domain.oferta.OfertaVagas;
import br.com.painelofertas.domain.oferta.Remanejamento;
import br.com.painelofertas.infrastructure.persistence.entity.CotaGeresEntity;
import br.com.painelofertas.infrastructure.persistence.entity.MovimentoFilaEntity;
import br.com.painelofertas.infrastructure.persistence.entity.OfertaVagasEntity;
import br.com.painelofertas.infrastructure.persistence.entity.RemanejamentoEntity;

/** Conversões de oferta, cotas, remanejamentos e movimentos de fila. */
public final class OfertaMapper {

    private OfertaMapper() {
    }

    public static OfertaVagas paraDominio(OfertaVagasEntity entidade) {
        return new OfertaVagas(entidade.getId(), CompetenciaMapper.paraCompetencia(entidade.getCompetencia()),
                entidade.getItemId(), entidade.getUnidadeId(),
                entidade.getCotas().stream().map(OfertaMapper::paraDominio).toList());
    }

    private static CotaGeres paraDominio(CotaGeresEntity entidade) {
        return new CotaGeres(entidade.getId(), entidade.getGeresId(), entidade.getVagasOfertadas(),
                entidade.getVagasOcupadas(), entidade.getAtendimentosRealizados(), entidade.getFaltas());
    }

    /** Copia o estado do agregado para a entidade gerenciada, preservando as cotas existentes. */
    public static void copiar(OfertaVagas oferta, OfertaVagasEntity entidade) {
        entidade.setCompetencia(CompetenciaMapper.paraData(oferta.getCompetencia()));
        entidade.setItemId(oferta.getItemId());
        entidade.setUnidadeId(oferta.getUnidadeId());
        entidade.getCotas().removeIf(cotaEntidade -> oferta.cotaDa(cotaEntidade.getGeresId()).isEmpty());
        for (CotaGeres cota : oferta.getCotas()) {
            CotaGeresEntity cotaEntidade = entidade.getCotas().stream()
                    .filter(existente -> existente.getGeresId().equals(cota.getGeresId()))
                    .findFirst()
                    .orElseGet(() -> {
                        CotaGeresEntity nova = new CotaGeresEntity();
                        nova.setGeresId(cota.getGeresId());
                        entidade.adicionarCota(nova);
                        return nova;
                    });
            cotaEntidade.setVagasOfertadas(cota.getVagasOfertadas());
            cotaEntidade.setVagasOcupadas(cota.getVagasOcupadas());
            cotaEntidade.setAtendimentosRealizados(cota.getAtendimentosRealizados());
            cotaEntidade.setFaltas(cota.getFaltas());
        }
    }

    public static Remanejamento paraDominio(RemanejamentoEntity entidade) {
        return new Remanejamento(entidade.getId(), entidade.getOfertaId(), entidade.getGeresOrigemId(),
                entidade.getGeresDestinoId(), entidade.getQuantidade(), entidade.getJustificativa(),
                entidade.getUsuarioId(), entidade.getUsuarioNome(), entidade.getDataHora());
    }

    public static RemanejamentoEntity paraEntidade(Remanejamento remanejamento) {
        return new RemanejamentoEntity(remanejamento.id(), remanejamento.ofertaId(), remanejamento.geresOrigemId(),
                remanejamento.geresDestinoId(), remanejamento.quantidade(), remanejamento.justificativa(),
                remanejamento.usuarioId(), remanejamento.usuarioNome(), remanejamento.dataHora());
    }

    public static MovimentoFila paraDominio(MovimentoFilaEntity entidade) {
        return new MovimentoFila(entidade.getId(), CompetenciaMapper.paraCompetencia(entidade.getCompetencia()),
                entidade.getItemId(), entidade.getGeresId(), entidade.getFilaAtual(), entidade.getEntradas(),
                entidade.getSaidas());
    }

    public static MovimentoFilaEntity paraEntidade(MovimentoFila movimento) {
        return new MovimentoFilaEntity(movimento.getId(), CompetenciaMapper.paraData(movimento.getCompetencia()),
                movimento.getItemId(), movimento.getGeresId(), movimento.getFilaAtual(), movimento.getEntradas(),
                movimento.getSaidas());
    }
}
