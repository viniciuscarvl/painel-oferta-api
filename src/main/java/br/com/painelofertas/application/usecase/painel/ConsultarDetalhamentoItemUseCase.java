package br.com.painelofertas.application.usecase.painel;

import br.com.painelofertas.application.port.ConsultaConsolidadaPort;
import br.com.painelofertas.domain.comum.Periodo;
import br.com.painelofertas.domain.comum.RecursoNaoEncontradoException;
import br.com.painelofertas.domain.item.ItemAgendamento;
import br.com.painelofertas.domain.item.ItemAgendamentoRepository;
import br.com.painelofertas.domain.painel.CalculadoraIndicadores;
import br.com.painelofertas.domain.painel.IndicadoresItem;
import br.com.painelofertas.domain.painel.ParametrosPainelRepository;

import java.util.List;

/** UC10 — Consultar detalhamento do item. */
public class ConsultarDetalhamentoItemUseCase {

    private final ConsultaConsolidadaPort consulta;
    private final ItemAgendamentoRepository itens;
    private final ParametrosPainelRepository parametrosRepository;
    private final CalculadoraIndicadores calculadora;

    public ConsultarDetalhamentoItemUseCase(ConsultaConsolidadaPort consulta, ItemAgendamentoRepository itens,
                                            ParametrosPainelRepository parametrosRepository,
                                            CalculadoraIndicadores calculadora) {
        this.consulta = consulta;
        this.itens = itens;
        this.parametrosRepository = parametrosRepository;
        this.calculadora = calculadora;
    }

    public DetalhamentoItem executar(Long itemId, Periodo periodo, Long geresId) {
        ItemAgendamento item = itens.buscarPorId(itemId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Item de agendamento não encontrado."));
        IndicadoresItem indicadores = calculadora.calcular(
                consulta.consolidarItem(itemId, periodo, geresId), parametrosRepository.obter());
        int meses = periodo.quantidadeMeses();
        List<DetalhamentoItem.DemandaPorGeres> demanda = consulta.listaPorGeres(itemId, periodo, geresId).stream()
                .map(linha -> new DetalhamentoItem.DemandaPorGeres(linha.geresId(), linha.filaAtual(),
                        (double) linha.entradas() / meses, (double) linha.saidas() / meses))
                .toList();
        return new DetalhamentoItem(item, periodo, indicadores, demanda,
                consulta.ofertaPorUnidade(itemId, periodo, geresId),
                consulta.ofertaPorGeres(itemId, periodo, geresId),
                consulta.serieMensal(itemId, periodo, geresId));
    }
}
