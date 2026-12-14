package br.com.painelofertas.domain.oferta;

import br.com.painelofertas.domain.comum.RegraNegocioException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.YearMonth;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OfertaVagasTest {

    private static final long RECIFE = 1L;
    private static final long CARUARU = 4L;
    private static final long PETROLINA = 8L;

    private OfertaVagas oferta;

    @BeforeEach
    void criarOferta() {
        oferta = OfertaVagas.nova(YearMonth.of(2026, 4), 10L, 20L);
        oferta.adicionarCota(RECIFE, 60);
        oferta.adicionarCota(CARUARU, 40);
    }

    @Test
    void somaAsVagasDasCotas() {
        assertThat(oferta.totalOfertado()).isEqualTo(100);
        assertThat(oferta.possuiOcupacao()).isFalse();
    }

    @Test
    void naoAceitaDuasCotasDaMesmaGeres() {
        assertThatThrownBy(() -> oferta.adicionarCota(RECIFE, 5)).isInstanceOf(RegraNegocioException.class);
    }

    @Test
    void naoAceitaCotaSemVagas() {
        assertThatThrownBy(() -> oferta.adicionarCota(PETROLINA, 0)).isInstanceOf(RegraNegocioException.class);
    }

    @Test
    void exigeAoMenosUmaCota() {
        OfertaVagas vazia = OfertaVagas.nova(YearMonth.of(2026, 4), 10L, 20L);
        assertThatThrownBy(vazia::validarCotas).isInstanceOf(RegraNegocioException.class);
    }

    @Test
    void registraProducaoDentroDosLimites() {
        oferta.registrarProducao(RECIFE, 50, 44, 6);

        CotaGeres cota = oferta.cotaDa(RECIFE).orElseThrow();
        assertThat(cota.getVagasOcupadas()).isEqualTo(50);
        assertThat(cota.vagasLivres()).isEqualTo(10);
        assertThat(oferta.possuiOcupacao()).isTrue();
    }

    @Test
    void rejeitaOcupacaoMaiorQueAsVagas() {
        assertThatThrownBy(() -> oferta.registrarProducao(RECIFE, 61, 0, 0))
                .isInstanceOf(RegraNegocioException.class);
    }

    @Test
    void rejeitaRealizadosMaisFaltasAcimaDaOcupacao() {
        assertThatThrownBy(() -> oferta.registrarProducao(RECIFE, 10, 8, 3))
                .isInstanceOf(RegraNegocioException.class);
    }

    @Test
    void remanejaVagasLivresSemAlterarOTotal() {
        oferta.registrarProducao(RECIFE, 50, 50, 0);

        oferta.remanejar(RECIFE, CARUARU, 10);

        assertThat(oferta.cotaDa(RECIFE).orElseThrow().getVagasOfertadas()).isEqualTo(50);
        assertThat(oferta.cotaDa(CARUARU).orElseThrow().getVagasOfertadas()).isEqualTo(50);
        assertThat(oferta.totalOfertado()).isEqualTo(100);
    }

    @Test
    void criaACotaDeDestinoQuandoNaoExiste() {
        oferta.remanejar(CARUARU, PETROLINA, 15);

        assertThat(oferta.cotaDa(PETROLINA).orElseThrow().getVagasOfertadas()).isEqualTo(15);
        assertThat(oferta.totalOfertado()).isEqualTo(100);
    }

    @Test
    void naoRemanejaMaisQueAsVagasLivres() {
        oferta.registrarProducao(RECIFE, 55, 55, 0);

        assertThatThrownBy(() -> oferta.remanejar(RECIFE, CARUARU, 6))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("vagas livres");
    }

    @Test
    void naoRemanejaParaAMesmaGeres() {
        assertThatThrownBy(() -> oferta.remanejar(RECIFE, RECIFE, 1)).isInstanceOf(RegraNegocioException.class);
    }
}
