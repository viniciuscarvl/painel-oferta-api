package br.com.painelofertas.domain.painel;

import br.com.painelofertas.domain.comum.RegraNegocioException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatNoException;

class ParametrosPainelTest {

    @Test
    void aceitaOsValoresPadrao() {
        assertThatNoException().isThrownBy(ParametrosPainel::padrao);
    }

    @Test
    void rejeitaLimitesForaDeOrdem() {
        assertThatThrownBy(() -> new ParametrosPainel(0.7, 1.3, 0.9, 0.7, 3.0, 1.5, 5.0))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("crescentes");
    }

    @Test
    void rejeitaOcupacaoMinimaAcimaDeCemPorCento() {
        assertThatThrownBy(() -> new ParametrosPainel(1.2, 1.3, 0.9, 0.7, 1.5, 3.0, 5.0))
                .isInstanceOf(RegraNegocioException.class);
    }
}
