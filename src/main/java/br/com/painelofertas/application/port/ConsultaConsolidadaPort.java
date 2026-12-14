package br.com.painelofertas.application.port;

import br.com.painelofertas.domain.comum.Periodo;
import br.com.painelofertas.domain.painel.DadosConsolidados;

import java.time.YearMonth;
import java.util.List;
import java.util.Map;

/**
 * Lado de leitura do painel: somas por item, Geres, unidade e competência, feitas no banco (RNF04).
 * Quando {@code geresId} é informado, só entram as cotas e os movimentos daquela Geres.
 */
public interface ConsultaConsolidadaPort {

    Map<Long, DadosConsolidados> consolidarPorItem(Periodo periodo, Long geresId);

    DadosConsolidados consolidarItem(Long itemId, Periodo periodo, Long geresId);

    List<DemandaGeres> listaPorGeres(Long itemId, Periodo periodo, Long geresId);

    List<OfertaUnidade> ofertaPorUnidade(Long itemId, Periodo periodo, Long geresId);

    List<OfertaGeres> ofertaPorGeres(Long itemId, Periodo periodo, Long geresId);

    List<PontoSerie> serieMensal(Long itemId, Periodo periodo, Long geresId);

    List<YearMonth> competenciasComDados();

    /** Fila na competência final e somas de entradas e saídas no período. */
    record DemandaGeres(Long geresId, long filaAtual, long entradas, long saidas) {
    }

    record OfertaUnidade(Long unidadeId, long ofertadas, long ocupadas) {
    }

    record OfertaGeres(Long geresId, long ofertadas, long ocupadas) {
    }

    record PontoSerie(YearMonth competencia, long ofertadas, long ocupadas, long entradas, long saidas,
                      long filaAtual) {
    }
}
