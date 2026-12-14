package br.com.painelofertas.application.usecase.painel;

import br.com.painelofertas.application.port.ConsultaConsolidadaPort.OfertaGeres;
import br.com.painelofertas.application.port.ConsultaConsolidadaPort.OfertaUnidade;
import br.com.painelofertas.application.port.ConsultaConsolidadaPort.PontoSerie;
import br.com.painelofertas.domain.comum.Periodo;
import br.com.painelofertas.domain.item.ItemAgendamento;
import br.com.painelofertas.domain.painel.IndicadoresItem;

import java.util.List;

public record DetalhamentoItem(ItemAgendamento item, Periodo periodo, IndicadoresItem indicadores,
                               List<DemandaPorGeres> listaPorGeres, List<OfertaUnidade> ofertaPorUnidade,
                               List<OfertaGeres> ofertaPorGeres, List<PontoSerie> serieMensal) {

    /** Fila na competência final e médias mensais de entradas e saídas de uma Geres. */
    public record DemandaPorGeres(Long geresId, long filaAtual, double mediaEntradas, double mediaSaidas) {
    }
}
