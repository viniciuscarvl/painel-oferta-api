package br.com.painelofertas.domain.usuario;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UsuarioTest {

    @Test
    void gestorRegionalSoRegistraFilaDaPropriaGeres() {
        Usuario regional = new Usuario(1L, "Ana", "ana@x", "h", Perfil.GESTOR_REGIONAL, 4L, true);

        assertThat(regional.podeRegistrarFilaDa(4L)).isTrue();
        assertThat(regional.podeRegistrarFilaDa(5L)).isFalse();
    }

    @Test
    void gestorCentralRegistraFilaDeQualquerGeres() {
        Usuario central = new Usuario(2L, "Bia", "bia@x", "h", Perfil.GESTOR_CENTRAL, null, true);

        assertThat(central.podeRegistrarFilaDa(9L)).isTrue();
    }
}
