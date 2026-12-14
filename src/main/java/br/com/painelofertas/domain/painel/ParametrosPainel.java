package br.com.painelofertas.domain.painel;

import br.com.painelofertas.domain.comum.Validacao;

/** Limiares configuráveis do cálculo do score e do diagnóstico (seção 5.4 dos requisitos). */
public record ParametrosPainel(double ocupacaoMinima, double coberturaMaximaEquilibrio,
                               double coberturaMinimaRiscoVazio, double pesoInsuficienciaOferta,
                               double limiteVerde, double limiteAmarelo, double limiteLaranja) {

    private static final double PESO_MAXIMO = 5.0;

    public ParametrosPainel {
        Validacao.verdadeiro(ocupacaoMinima > 0 && ocupacaoMinima <= 1,
                "A ocupação mínima deve ser maior que 0 e no máximo 1 (100%).");
        Validacao.verdadeiro(coberturaMinimaRiscoVazio > 0 && coberturaMinimaRiscoVazio < 1,
                "A cobertura mínima de risco de vazio deve ficar entre 0 e 1.");
        Validacao.verdadeiro(coberturaMaximaEquilibrio >= 1,
                "A cobertura máxima de equilíbrio deve ser no mínimo 1.");
        Validacao.verdadeiro(pesoInsuficienciaOferta >= 0 && pesoInsuficienciaOferta <= PESO_MAXIMO,
                "O peso da insuficiência de oferta deve ficar entre 0 e 5.");
        Validacao.verdadeiro(limiteVerde > 0 && limiteVerde < limiteAmarelo && limiteAmarelo < limiteLaranja,
                "Os limites devem ser crescentes: 0 < verde < amarelo < laranja.");
    }

    public static ParametrosPainel padrao() {
        return new ParametrosPainel(0.70, 1.30, 0.90, 0.70, 1.5, 3.0, 5.0);
    }
}
