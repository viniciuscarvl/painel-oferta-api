package br.com.painelofertas.domain.oferta;

import br.com.painelofertas.domain.comum.Validacao;

import java.time.LocalDateTime;

/** Registro imutável de uma transferência de vagas entre cotas (RN11, RN12). */
public record Remanejamento(Long id, Long ofertaId, Long geresOrigemId, Long geresDestinoId, int quantidade,
                            String justificativa, Long usuarioId, String usuarioNome, LocalDateTime dataHora) {

    private static final int TAMANHO_JUSTIFICATIVA = 500;

    public static Remanejamento registrar(Long ofertaId, Long geresOrigemId, Long geresDestinoId, int quantidade,
                                          String justificativa, Long usuarioId, String usuarioNome,
                                          LocalDateTime dataHora) {
        String texto = Validacao.textoObrigatorio(justificativa, "Justificativa", TAMANHO_JUSTIFICATIVA);
        return new Remanejamento(null, ofertaId, geresOrigemId, geresDestinoId, quantidade, texto, usuarioId,
                usuarioNome, dataHora);
    }
}
