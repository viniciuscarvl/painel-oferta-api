package br.com.painelofertas.domain.usuario;

import java.util.Objects;

/** Usuário do sistema e suas permissões sobre dados regionais (RN10). */
public record Usuario(Long id, String nome, String email, String senhaHash, Perfil perfil, Long geresId,
                      boolean ativo) {

    public boolean podeRegistrarFilaDa(Long geresIdMovimento) {
        if (perfil != Perfil.GESTOR_REGIONAL) {
            return true;
        }
        return Objects.equals(geresId, geresIdMovimento);
    }
}
