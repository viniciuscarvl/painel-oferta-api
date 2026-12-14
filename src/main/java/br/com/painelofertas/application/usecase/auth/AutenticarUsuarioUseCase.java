package br.com.painelofertas.application.usecase.auth;

import br.com.painelofertas.application.port.CodificadorSenha;
import br.com.painelofertas.application.port.GeradorToken;
import br.com.painelofertas.application.port.TokenAcesso;
import br.com.painelofertas.domain.usuario.Usuario;
import br.com.painelofertas.domain.usuario.UsuarioRepository;

/** UC01 — Autenticar usuário. */
public class AutenticarUsuarioUseCase {

    private final UsuarioRepository usuarios;
    private final CodificadorSenha codificadorSenha;
    private final GeradorToken geradorToken;

    public AutenticarUsuarioUseCase(UsuarioRepository usuarios, CodificadorSenha codificadorSenha,
                                    GeradorToken geradorToken) {
        this.usuarios = usuarios;
        this.codificadorSenha = codificadorSenha;
        this.geradorToken = geradorToken;
    }

    public TokenAcesso executar(String email, String senha) {
        if (email == null || senha == null) {
            throw new CredenciaisInvalidasException();
        }
        Usuario usuario = usuarios.buscarPorEmail(email.trim().toLowerCase())
                .filter(Usuario::ativo)
                .filter(encontrado -> codificadorSenha.confere(senha, encontrado.senhaHash()))
                .orElseThrow(CredenciaisInvalidasException::new);
        return geradorToken.gerar(usuario);
    }
}
