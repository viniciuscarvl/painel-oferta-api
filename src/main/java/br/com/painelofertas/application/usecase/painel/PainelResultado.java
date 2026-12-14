package br.com.painelofertas.application.usecase.painel;

import br.com.painelofertas.domain.comum.Periodo;
import br.com.painelofertas.domain.painel.Classificacao;
import br.com.painelofertas.domain.painel.ParametrosPainel;

import java.util.List;
import java.util.Map;

/** Linhas do painel ordenadas por score decrescente e a contagem de itens por classificação. */
public record PainelResultado(Periodo periodo, ParametrosPainel parametros, List<LinhaPainel> linhas,
                              Map<Classificacao, Long> resumo) {
}
