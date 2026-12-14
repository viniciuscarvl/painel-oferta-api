package br.com.painelofertas.infrastructure.security;

import br.com.painelofertas.application.port.ContextoUsuario;
import br.com.painelofertas.domain.comum.OperacaoNaoPermitidaException;
import br.com.painelofertas.domain.usuario.Usuario;
import br.com.painelofertas.domain.usuario.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

/** Recupera o usuário do token da requisição, com os dados atuais do banco. */
@Component
@RequiredArgsConstructor
public class SpringContextoUsuario implements ContextoUsuario {

    private final UsuarioRepository usuarios;

    @Override
    public Usuario usuarioAtual() {
        Authentication autenticacao = SecurityContextHolder.getContext().getAuthentication();
        if (autenticacao == null || !autenticacao.isAuthenticated()) {
            throw new OperacaoNaoPermitidaException("Usuário não autenticado.");
        }
        Long id = Long.valueOf(autenticacao.getName());
        return usuarios.buscarPorId(id)
                .filter(Usuario::ativo)
                .orElseThrow(() -> new OperacaoNaoPermitidaException("Usuário inativo ou inexistente."));
    }
}
