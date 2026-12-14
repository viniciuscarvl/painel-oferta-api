package br.com.painelofertas.domain.painel;

/**
 * Indicadores calculados de um item. Valores {@code null} representam infinito ou indefinido.
 */
public record IndicadoresItem(
        double oferta,
        double ocupacao,
        double demandaMensal,
        long filaAtual,
        double percentualOcupacao,
        double perdaPrimaria,
        double perdaSecundaria,
        double cobertura,
        double pressaoFila,
        Double ofertaVsFila,
        double scoreRisco,
        Classificacao classificacao,
        double vagasLivres,
        Double mesesParaZerarFila,
        DiagnosticoAssistencial diagnostico,
        double crescimentoMensal,
        Double prazoRealista,
        double mediaEntradas,
        double mediaSaidas) {
}
