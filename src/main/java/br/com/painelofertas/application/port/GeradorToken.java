package br.com.painelofertas.application.port;

import br.com.painelofertas.domain.usuario.Usuario;

public interface GeradorToken {

    TokenAcesso gerar(Usuario usuario);
}
