package br.com.painelofertas.application.usecase.oferta;

public record DadosRemanejamento(Long geresOrigemId, Long geresDestinoId, int quantidade, String justificativa) {
}
