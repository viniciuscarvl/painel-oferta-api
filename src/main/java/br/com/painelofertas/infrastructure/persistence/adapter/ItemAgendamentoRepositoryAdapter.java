package br.com.painelofertas.infrastructure.persistence.adapter;

import br.com.painelofertas.domain.item.ItemAgendamento;
import br.com.painelofertas.domain.item.ItemAgendamentoRepository;
import br.com.painelofertas.infrastructure.persistence.jpa.ItemAgendamentoJpaRepository;
import br.com.painelofertas.infrastructure.persistence.mapper.CadastroMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ItemAgendamentoRepositoryAdapter implements ItemAgendamentoRepository {

    private final ItemAgendamentoJpaRepository jpa;

    @Override
    public ItemAgendamento salvar(ItemAgendamento item) {
        return CadastroMapper.paraDominio(jpa.save(CadastroMapper.paraEntidade(item)));
    }

    @Override
    public Optional<ItemAgendamento> buscarPorId(Long id) {
        return jpa.findById(id).map(CadastroMapper::paraDominio);
    }

    @Override
    public boolean existeCodigo(String codigo, Long ignorarId) {
        return ignorarId == null
                ? jpa.existsByCodigoIgnoreCase(codigo)
                : jpa.existsByCodigoIgnoreCaseAndIdNot(codigo, ignorarId);
    }

    @Override
    public List<ItemAgendamento> listar(String busca, Boolean ativo) {
        return jpa.pesquisar(Pesquisa.padrao(busca), ativo).stream().map(CadastroMapper::paraDominio).toList();
    }
}
