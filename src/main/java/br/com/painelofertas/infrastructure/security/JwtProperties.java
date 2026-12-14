package br.com.painelofertas.infrastructure.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuração do token de acesso. O segredo precisa ter ao menos 32 caracteres (HS256).
 */
@ConfigurationProperties(prefix = "app.jwt")
public record JwtProperties(String segredo, long validadeHoras) {

    private static final int TAMANHO_MINIMO_SEGREDO = 32;

    public JwtProperties {
        if (segredo == null || segredo.length() < TAMANHO_MINIMO_SEGREDO) {
            throw new IllegalStateException("app.jwt.segredo deve ter ao menos 32 caracteres.");
        }
        if (validadeHoras <= 0) {
            validadeHoras = 8;
        }
    }
}
