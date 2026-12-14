package br.com.painelofertas.domain.item;

import java.util.List;
import java.util.Optional;

public interface ItemAgendamentoRepository {

    ItemAgendamento salvar(ItemAgendamento item);

    Optional<ItemAgendamento> buscarPorId(Long id);

    boolean existeCodigo(String codigo, Long ignorarId);

    List<ItemAgendamento> listar(String busca, Boolean ativo);
}
