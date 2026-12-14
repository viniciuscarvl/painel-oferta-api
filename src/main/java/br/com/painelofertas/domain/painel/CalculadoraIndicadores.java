package br.com.painelofertas.domain.painel;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Serviço de domínio que aplica as fórmulas RN13 a RN20. Não guarda estado. */
public class CalculadoraIndicadores {

    private static final int CASAS_DECIMAIS = 4;
    private static final double DENOMINADOR_DEMANDA_ZERO = 1.0;

    public IndicadoresItem calcular(DadosConsolidados dados, ParametrosPainel parametros) {
        int meses = Math.max(1, dados.meses());
        double oferta = (double) dados.vagasOfertadas() / meses;
        double ocupacao = (double) dados.vagasOcupadas() / meses;
        double demanda = (double) dados.entradas() / meses;
        double saidas = (double) dados.saidas() / meses;
        long fila = dados.filaAtual();

        double percentualOcupacao = dividirOuZero(ocupacao, oferta);
        double perdaPrimaria = dividirOuZero(oferta - ocupacao, oferta);
        double perdaSecundaria = dividirOuZero(dados.faltas(), dados.vagasOcupadas());
        double denominadorDemanda = demanda == 0 ? DENOMINADOR_DEMANDA_ZERO : demanda;
        double cobertura = oferta / denominadorDemanda;
        double pressao = fila / denominadorDemanda;
        Double ofertaVsFila = fila == 0 ? null : oferta / fila;
        double vagasLivres = oferta - ocupacao;
        double score = calcularScore(pressao, cobertura, parametros);

        return new IndicadoresItem(
                arredondar(oferta),
                arredondar(ocupacao),
                arredondar(demanda),
                fila,
                arredondar(percentualOcupacao),
                arredondar(perdaPrimaria),
                arredondar(perdaSecundaria),
                arredondar(cobertura),
                arredondar(pressao),
                arredondar(ofertaVsFila),
                arredondar(score),
                classificar(score, parametros),
                arredondar(vagasLivres),
                arredondar(mesesParaZerarFila(fila, vagasLivres)),
                diagnosticar(cobertura, pressao, percentualOcupacao, parametros),
                arredondar(demanda - oferta),
                arredondar(prazoRealista(fila, oferta, demanda)),
                arredondar(demanda),
                arredondar(saidas));
    }

    /** RN18: pressão da fila agravada pela insuficiência da oferta. */
    double calcularScore(double pressao, double cobertura, ParametrosPainel parametros) {
        double insuficiencia = cobertura == 0 ? 1.0 : Math.min(1.0, 1.0 / cobertura);
        return pressao * (1 + parametros.pesoInsuficienciaOferta() * insuficiencia);
    }

    /** RN19. */
    Classificacao classificar(double score, ParametrosPainel parametros) {
        if (score <= parametros.limiteVerde()) {
            return Classificacao.VERDE;
        }
        if (score <= parametros.limiteAmarelo()) {
            return Classificacao.AMARELO;
        }
        if (score <= parametros.limiteLaranja()) {
            return Classificacao.LARANJA;
        }
        return Classificacao.VERMELHO;
    }

    /** RN20, avaliada na ordem da regra. */
    DiagnosticoAssistencial diagnosticar(double cobertura, double pressao, double percentualOcupacao,
                                         ParametrosPainel parametros) {
        boolean ocupacaoAdequada = percentualOcupacao >= parametros.ocupacaoMinima();
        if (cobertura < parametros.coberturaMinimaRiscoVazio()) {
            return DiagnosticoAssistencial.VAZIO_ASSISTENCIAL;
        }
        if (cobertura < 1) {
            return DiagnosticoAssistencial.RISCO_DE_VAZIO;
        }
        if (pressao > 1) {
            return ocupacaoAdequada
                    ? DiagnosticoAssistencial.PARADOXO_OPERACIONAL
                    : DiagnosticoAssistencial.INEFICIENCIA_CRITICA;
        }
        if (cobertura <= parametros.coberturaMaximaEquilibrio()) {
            return DiagnosticoAssistencial.EQUILIBRIO_ASSISTENCIAL;
        }
        return ocupacaoAdequada
                ? DiagnosticoAssistencial.SOBREOFERTA_GERENCIADA
                : DiagnosticoAssistencial.SOBREOFERTA_COM_OCIOSIDADE;
    }

    /** RN16: null quando a fila nunca zera (sem vagas livres). */
    private Double mesesParaZerarFila(long fila, double vagasLivres) {
        if (fila == 0) {
            return 0.0;
        }
        return vagasLivres <= 0 ? null : fila / vagasLivres;
    }

    /** RN16: null quando a oferta não supera a demanda. */
    private Double prazoRealista(long fila, double oferta, double demanda) {
        if (oferta <= demanda) {
            return null;
        }
        return fila / (oferta - demanda);
    }

    private static double dividirOuZero(double numerador, double denominador) {
        return denominador == 0 ? 0.0 : numerador / denominador;
    }

    private static Double arredondar(Double valor) {
        if (valor == null) {
            return null;
        }
        return BigDecimal.valueOf(valor).setScale(CASAS_DECIMAIS, RoundingMode.HALF_UP).doubleValue();
    }

    private static double arredondar(double valor) {
        return BigDecimal.valueOf(valor).setScale(CASAS_DECIMAIS, RoundingMode.HALF_UP).doubleValue();
    }
}
