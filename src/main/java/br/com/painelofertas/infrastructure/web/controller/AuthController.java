package br.com.painelofertas.infrastructure.web.controller;

import br.com.painelofertas.application.usecase.auth.AutenticarUsuarioUseCase;
import br.com.painelofertas.infrastructure.web.dto.AuthDtos.LoginRequest;
import br.com.painelofertas.infrastructure.web.dto.AuthDtos.LoginResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AutenticarUsuarioUseCase autenticarUsuario;

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest requisicao) {
        return LoginResponse.de(autenticarUsuario.executar(requisicao.email(), requisicao.senha()));
    }
}
