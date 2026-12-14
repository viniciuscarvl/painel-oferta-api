package br.com.painelofertas.infrastructure.web.dto;

import br.com.painelofertas.application.port.TokenAcesso;
import br.com.painelofertas.domain.usuario.Perfil;
import br.com.painelofertas.domain.usuario.Usuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.time.Instant;

public final class AuthDtos {

    private AuthDtos() {
    }

    public record LoginRequest(@NotBlank @Email String email, @NotBlank String senha) {
    }

    public record UsuarioResponse(Long id, String nome, String email, Perfil perfil, Long geresId) {

        public static UsuarioResponse de(Usuario usuario) {
            return new UsuarioResponse(usuario.id(), usuario.nome(), usuario.email(), usuario.perfil(),
                    usuario.geresId());
        }
    }

    public record LoginResponse(String token, Instant expiraEm, UsuarioResponse usuario) {

        public static LoginResponse de(TokenAcesso acesso) {
            return new LoginResponse(acesso.token(), acesso.expiraEm(), UsuarioResponse.de(acesso.usuario()));
        }
    }
}
