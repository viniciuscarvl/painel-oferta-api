package br.com.painelofertas.infrastructure.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "app.cors")
public record CorsProperties(List<String> origens) {

    public CorsProperties {
        origens = origens == null ? List.of() : List.copyOf(origens);
    }
}
