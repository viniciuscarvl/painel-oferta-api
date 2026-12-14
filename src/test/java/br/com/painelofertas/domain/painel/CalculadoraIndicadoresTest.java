package br.com.painelofertas.domain.painel;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class CalculadoraIndicadoresTest {

    private final CalculadoraIndicadores calculadora = new CalculadoraIndicadores();
    private final ParametrosPainel parametros = ParametrosPainel.padrao();

    private static DadosConsolidados abril(long oferta, long ocupacao, long demanda, long fila) {
        return new DadosConsolidados(1, oferta, ocupacao, 0, ocupacao, demanda, ocupacao, fila);
    }

    @DisplayName("reproduz a classificação e o diagnóstico dos 10 itens de abril/2026 do slide (fonte F3)")
    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "ALERGOLOGIA ADULTO,            76,   72,  101,   685, VERMELHO, VAZIO_ASSISTENCIAL",
            "COLONOSCOPIA ADULTO,         1076,  960,  908,  2682, LARANJA,  PARADOXO_OPERACIONAL",
            "DERMATOLOGIA ADULTO,         4750, 4617, 4077, 22260, VERMELHO, PARADOXO_OPERACIONAL",
            "AUDIOMETRIA,                 1695, 1456,  872,  7236, VERMELHO, PARADOXO_OPERACIONAL",
            "URODINAMICA COMPLETA ADULTO,    1,    1,   87,  4920, VERMELHO, VAZIO_ASSISTENCIAL",
            "ANGIOLOGIA,                  1401, 1387, 1668, 30927, VERMELHO, VAZIO_ASSISTENCIAL",
            "CITOLOGIA SIST RESPIRATORIO,   32,   26,   32,     2, VERDE,    EQUILIBRIO_ASSISTENCIAL",
            "MAMOGRAFIA,                  9599, 7836, 4565,  1132, VERDE,    SOBREOFERTA_GERENCIADA",
            "US ARTICULACAO,               826,  791, 2746, 34624, VERMELHO, VAZIO_ASSISTENCIAL",
            "AMB TRANSEXUALIDADE ADULTO,    54,   53,   47,   425, VERMELHO, PARADOXO_OPERACIONAL"
    })
    void reproduzSlide(String item, long oferta, long ocupacao, long demanda, long fila,
                       Classificacao classificacao, DiagnosticoAssistencial diagnostico) {
        IndicadoresItem indicadores = calculadora.calcular(abril(oferta, ocupacao, demanda, fila), parametros);

        assertThat(indicadores.classificacao()).isEqualTo(classificacao);
        assertThat(indicadores.diagnostico()).isEqualTo(diagnostico);
    }

    @Test
    void calculaAsFormulasDoItemAlergologia() {
        IndicadoresItem i = calculadora.calcular(
                new DadosConsolidados(1, 76, 72, 9, 63, 101, 70, 685), parametros);

        assertThat(i.percentualOcupacao()).isCloseTo(0.9474, within(1e-4));
        assertThat(i.perdaPrimaria()).isCloseTo(0.0526, within(1e-4));
        assertThat(i.perdaSecundaria()).isCloseTo(0.125, within(1e-4));
        assertThat(i.cobertura()).isCloseTo(0.7525, within(1e-4));
        assertThat(i.pressaoFila()).isCloseTo(6.7822, within(1e-4));
        assertThat(i.ofertaVsFila()).isCloseTo(0.1109, within(1e-4));
        assertThat(i.vagasLivres()).isEqualTo(4.0);
        assertThat(i.mesesParaZerarFila()).isCloseTo(171.25, within(1e-4));
        assertThat(i.crescimentoMensal()).isEqualTo(25.0);
        assertThat(i.prazoRealista()).isNull();
        assertThat(i.mediaSaidas()).isEqualTo(70.0);
        assertThat(i.scoreRisco()).isCloseTo(11.5298, within(1e-3));
    }

    @Test
    void usaMediasMensaisQuandoOPeriodoTemMaisDeUmMes() {
        IndicadoresItem i = calculadora.calcular(new DadosConsolidados(2, 200, 100, 0, 100, 300, 80, 50),
                parametros);

        assertThat(i.oferta()).isEqualTo(100.0);
        assertThat(i.ocupacao()).isEqualTo(50.0);
        assertThat(i.demandaMensal()).isEqualTo(150.0);
        assertThat(i.mediaSaidas()).isEqualTo(40.0);
        assertThat(i.filaAtual()).isEqualTo(50);
    }

    @Nested
    class CasosLimite {

        @Test
        void filaZeradaDeixaOfertaVsFilaIndefinidaEMesesZero() {
            IndicadoresItem i = calculadora.calcular(abril(10, 5, 10, 0), parametros);

            assertThat(i.ofertaVsFila()).isNull();
            assertThat(i.mesesParaZerarFila()).isZero();
        }

        @Test
        void semVagasLivresAFilaNuncaZera() {
            IndicadoresItem i = calculadora.calcular(abril(10, 10, 5, 30), parametros);

            assertThat(i.mesesParaZerarFila()).isNull();
            assertThat(i.prazoRealista()).isEqualTo(6.0);
        }

        @Test
        void demandaZeroUsaDenominadorUm() {
            IndicadoresItem i = calculadora.calcular(abril(10, 8, 0, 4), parametros);

            assertThat(i.cobertura()).isEqualTo(10.0);
            assertThat(i.pressaoFila()).isEqualTo(4.0);
        }

        @Test
        void semOfertaOsPercentuaisSaoZeroEOScoreUsaInsuficienciaMaxima() {
            IndicadoresItem i = calculadora.calcular(abril(0, 0, 10, 20), parametros);

            assertThat(i.percentualOcupacao()).isZero();
            assertThat(i.perdaPrimaria()).isZero();
            assertThat(i.scoreRisco()).isCloseTo(2.0 * 1.7, within(1e-9));
            assertThat(i.diagnostico()).isEqualTo(DiagnosticoAssistencial.VAZIO_ASSISTENCIAL);
        }
    }

    @Nested
    class Diagnostico {

        @Test
        void riscoDeVazioEntreCoberturaMinimaEUm() {
            assertThat(calculadora.diagnosticar(0.95, 0.5, 0.9, parametros))
                    .isEqualTo(DiagnosticoAssistencial.RISCO_DE_VAZIO);
        }

        @Test
        void ineficienciaCriticaComFilaAltaEOciosidade() {
            assertThat(calculadora.diagnosticar(1.1, 2.0, 0.5, parametros))
                    .isEqualTo(DiagnosticoAssistencial.INEFICIENCIA_CRITICA);
        }

        @Test
        void sobreofertaComOciosidade() {
            assertThat(calculadora.diagnosticar(2.0, 0.2, 0.5, parametros))
                    .isEqualTo(DiagnosticoAssistencial.SOBREOFERTA_COM_OCIOSIDADE);
        }
    }

    @ParameterizedTest
    @CsvSource({"1.5, VERDE", "1.51, AMARELO", "3.0, AMARELO", "4.99, LARANJA", "5.01, VERMELHO"})
    void classificaPelasFaixasDoScore(double score, Classificacao esperada) {
        assertThat(calculadora.classificar(score, parametros)).isEqualTo(esperada);
    }
}
