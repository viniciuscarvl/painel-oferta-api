package br.com.painelofertas.application.usecase.painel;

import br.com.painelofertas.domain.comum.Periodo;
import br.com.painelofertas.domain.painel.Classificacao;
import br.com.painelofertas.domain.painel.DiagnosticoAssistencial;

public record FiltroPainel(Periodo periodo, Long geresId, Classificacao classificacao,
                           DiagnosticoAssistencial diagnostico) {
}
