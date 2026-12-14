package br.com.painelofertas.infrastructure.persistence.adapter;

import br.com.painelofertas.domain.usuario.Usuario;
import br.com.painelofertas.domain.usuario.UsuarioRepository;
import br.com.painelofertas.infrastructure.persistence.jpa.UsuarioJpaRepository;
import br.com.painelofertas.infrastructure.persistence.mapper.CadastroMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements UsuarioRepository {

    private final UsuarioJpaRepository jpa;

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return jpa.findByEmailIgnoreCase(email).map(CadastroMapper::paraDominio);
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return jpa.findById(id).map(CadastroMapper::paraDominio);
    }
}
