package br.com.painelofertas.infrastructure.security;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

final class ChaveJwt {

    private static final String ALGORITMO = "HmacSHA256";

    private ChaveJwt() {
    }

    static SecretKey de(JwtProperties propriedades) {
        return new SecretKeySpec(propriedades.segredo().getBytes(StandardCharsets.UTF_8), ALGORITMO);
    }
}
