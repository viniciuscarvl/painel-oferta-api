package br.com.painelofertas.application.port;

import br.com.painelofertas.domain.usuario.Usuario;

import java.time.Instant;

public record TokenAcesso(String token, Instant expiraEm, Usuario usuario) {
}
