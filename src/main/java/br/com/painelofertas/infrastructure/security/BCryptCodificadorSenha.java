package br.com.painelofertas.infrastructure.security;

import br.com.painelofertas.application.port.CodificadorSenha;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BCryptCodificadorSenha implements CodificadorSenha {

    private final PasswordEncoder passwordEncoder;

    @Override
    public boolean confere(String senhaInformada, String senhaHash) {
        return passwordEncoder.matches(senhaInformada, senhaHash);
    }
}
