package br.com.painelofertas.application.port;

import br.com.painelofertas.domain.usuario.Usuario;

/** Usuário autenticado na requisição atual. */
public interface ContextoUsuario {

    Usuario usuarioAtual();
}
