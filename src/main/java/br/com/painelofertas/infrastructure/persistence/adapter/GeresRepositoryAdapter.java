package br.com.painelofertas.infrastructure.persistence.adapter;

import br.com.painelofertas.domain.geres.Geres;
import br.com.painelofertas.domain.geres.GeresRepository;
import br.com.painelofertas.infrastructure.persistence.jpa.GeresJpaRepository;
import br.com.painelofertas.infrastructure.persistence.mapper.CadastroMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class GeresRepositoryAdapter implements GeresRepository {

    private final GeresJpaRepository jpa;

    @Override
    public Geres salvar(Geres geres) {
        return CadastroMapper.paraDominio(jpa.save(CadastroMapper.paraEntidade(geres)));
    }

    @Override
    public Optional<Geres> buscarPorId(Long id) {
        return jpa.findById(id).map(CadastroMapper::paraDominio);
    }

    @Override
    public boolean existeNumero(int numero, Long ignorarId) {
        return ignorarId == null ? jpa.existsByNumero(numero) : jpa.existsByNumeroAndIdNot(numero, ignorarId);
    }

    @Override
    public List<Geres> listar(String busca, Boolean ativo) {
        return jpa.pesquisar(Pesquisa.padrao(busca), ativo).stream().map(CadastroMapper::paraDominio).toList();
    }
}
