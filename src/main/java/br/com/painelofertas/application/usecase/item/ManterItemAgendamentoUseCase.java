package br.com.painelofertas.application.usecase.item;

import br.com.painelofertas.domain.comum.RecursoNaoEncontradoException;
import br.com.painelofertas.domain.comum.RegraNegocioException;
import br.com.painelofertas.domain.item.ItemAgendamento;
import br.com.painelofertas.domain.item.ItemAgendamentoRepository;

import java.util.List;

/** UC02 — Manter itens de agendamento. */
public class ManterItemAgendamentoUseCase {

    private final ItemAgendamentoRepository itens;

    public ManterItemAgendamentoUseCase(ItemAgendamentoRepository itens) {
        this.itens = itens;
    }

    public List<ItemAgendamento> listar(String busca, Boolean ativo) {
        return itens.listar(busca, ativo);
    }

    public ItemAgendamento buscar(Long id) {
        return itens.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Item de agendamento não encontrado."));
    }

    public ItemAgendamento cadastrar(DadosItemAgendamento dados) {
        ItemAgendamento item = ItemAgendamento.novo(dados.codigo(), dados.nome(), dados.tipo());
        garantirCodigoUnico(item.getCodigo(), null);
        return itens.salvar(item);
    }

    public ItemAgendamento atualizar(Long id, DadosItemAgendamento dados) {
        ItemAgendamento item = buscar(id);
        item.atualizar(dados.codigo(), dados.nome(), dados.tipo());
        garantirCodigoUnico(item.getCodigo(), id);
        return itens.salvar(item);
    }

    public ItemAgendamento inativar(Long id) {
        ItemAgendamento item = buscar(id);
        item.inativar();
        return itens.salvar(item);
    }

    public ItemAgendamento ativar(Long id) {
        ItemAgendamento item = buscar(id);
        item.ativar();
        return itens.salvar(item);
    }

    private void garantirCodigoUnico(String codigo, Long ignorarId) {
        if (itens.existeCodigo(codigo, ignorarId)) {
            throw new RegraNegocioException("Já existe item de agendamento com o código " + codigo + ".");
        }
    }
}
