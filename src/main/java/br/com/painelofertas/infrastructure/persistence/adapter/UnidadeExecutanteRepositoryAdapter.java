package br.com.painelofertas.infrastructure.persistence.adapter;

import br.com.painelofertas.domain.unidade.UnidadeExecutante;
import br.com.painelofertas.domain.unidade.UnidadeExecutanteRepository;
import br.com.painelofertas.infrastructure.persistence.jpa.UnidadeExecutanteJpaRepository;
import br.com.painelofertas.infrastructure.persistence.mapper.CadastroMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UnidadeExecutanteRepositoryAdapter implements UnidadeExecutanteRepository {

    private final UnidadeExecutanteJpaRepository jpa;

    @Override
    public UnidadeExecutante salvar(UnidadeExecutante unidade) {
        return CadastroMapper.paraDominio(jpa.save(CadastroMapper.paraEntidade(unidade)));
    }

    @Override
    public Optional<UnidadeExecutante> buscarPorId(Long id) {
        return jpa.findById(id).map(CadastroMapper::paraDominio);
    }

    @Override
    public boolean existeCnes(String cnes, Long ignorarId) {
        return ignorarId == null ? jpa.existsByCnes(cnes) : jpa.existsByCnesAndIdNot(cnes, ignorarId);
    }

    @Override
    public List<UnidadeExecutante> listar(String busca, Boolean ativo, Long geresId) {
        return jpa.pesquisar(Pesquisa.padrao(busca), ativo, geresId).stream()
                .map(CadastroMapper::paraDominio)
                .toList();
    }
}
