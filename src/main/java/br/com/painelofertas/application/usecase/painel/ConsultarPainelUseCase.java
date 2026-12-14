package br.com.painelofertas.application.usecase.painel;

import br.com.painelofertas.application.port.ConsultaConsolidadaPort;
import br.com.painelofertas.domain.item.ItemAgendamento;
import br.com.painelofertas.domain.item.ItemAgendamentoRepository;
import br.com.painelofertas.domain.painel.CalculadoraIndicadores;
import br.com.painelofertas.domain.painel.Classificacao;
import br.com.painelofertas.domain.painel.DadosConsolidados;
import br.com.painelofertas.domain.painel.ParametrosPainel;
import br.com.painelofertas.domain.painel.ParametrosPainelRepository;

import java.time.YearMonth;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/** UC09 — Consultar painel de gestão de oferta. */
public class ConsultarPainelUseCase {

    private final ConsultaConsolidadaPort consulta;
    private final ItemAgendamentoRepository itens;
    private final ParametrosPainelRepository parametrosRepository;
    private final CalculadoraIndicadores calculadora;

    public ConsultarPainelUseCase(ConsultaConsolidadaPort consulta, ItemAgendamentoRepository itens,
                                  ParametrosPainelRepository parametrosRepository,
                                  CalculadoraIndicadores calculadora) {
        this.consulta = consulta;
        this.itens = itens;
        this.parametrosRepository = parametrosRepository;
        this.calculadora = calculadora;
    }

    public PainelResultado executar(FiltroPainel filtro) {
        ParametrosPainel parametros = parametrosRepository.obter();
        Map<Long, DadosConsolidados> consolidados = consulta.consolidarPorItem(filtro.periodo(), filtro.geresId());
        Map<Long, ItemAgendamento> itensPorId = itens.listar(null, null).stream()
                .collect(Collectors.toMap(ItemAgendamento::getId, Function.identity()));

        List<LinhaPainel> todas = consolidados.entrySet().stream()
                .filter(entrada -> itensPorId.containsKey(entrada.getKey()))
                .map(entrada -> criarLinha(itensPorId.get(entrada.getKey()), entrada.getValue(), parametros))
                .sorted(Comparator.comparingDouble((LinhaPainel linha) -> linha.indicadores().scoreRisco())
                        .reversed())
                .toList();

        List<LinhaPainel> filtradas = todas.stream()
                .filter(linha -> filtro.classificacao() == null
                        || linha.indicadores().classificacao() == filtro.classificacao())
                .filter(linha -> filtro.diagnostico() == null
                        || linha.indicadores().diagnostico() == filtro.diagnostico())
                .toList();

        return new PainelResultado(filtro.periodo(), parametros, filtradas, resumir(todas));
    }

    public List<YearMonth> competenciasDisponiveis() {
        return consulta.competenciasComDados();
    }

    private LinhaPainel criarLinha(ItemAgendamento item, DadosConsolidados dados, ParametrosPainel parametros) {
        return new LinhaPainel(item.getId(), item.getCodigo(), item.getNome(),
                calculadora.calcular(dados, parametros));
    }

    private static Map<Classificacao, Long> resumir(List<LinhaPainel> linhas) {
        Map<Classificacao, Long> resumo = new EnumMap<>(Classificacao.class);
        for (Classificacao classificacao : Classificacao.values()) {
            resumo.put(classificacao, 0L);
        }
        linhas.forEach(linha -> resumo.merge(linha.indicadores().classificacao(), 1L, Long::sum));
        return resumo;
    }
}
