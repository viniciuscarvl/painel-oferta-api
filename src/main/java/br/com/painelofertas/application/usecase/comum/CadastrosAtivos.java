package br.com.painelofertas.application.usecase.comum;

import br.com.painelofertas.domain.comum.RecursoNaoEncontradoException;
import br.com.painelofertas.domain.comum.RegraNegocioException;
import br.com.painelofertas.domain.geres.Geres;
import br.com.painelofertas.domain.geres.GeresRepository;
import br.com.painelofertas.domain.item.ItemAgendamento;
import br.com.painelofertas.domain.item.ItemAgendamentoRepository;
import br.com.painelofertas.domain.unidade.UnidadeExecutante;
import br.com.painelofertas.domain.unidade.UnidadeExecutanteRepository;

/** Garante que os cadastros usados em ofertas, cotas e movimentos existem e estão ativos (RN04). */
public class CadastrosAtivos {

    private final ItemAgendamentoRepository itens;
    private final GeresRepository geresRepository;
    private final UnidadeExecutanteRepository unidades;

    public CadastrosAtivos(ItemAgendamentoRepository itens, GeresRepository geresRepository,
                           UnidadeExecutanteRepository unidades) {
        this.itens = itens;
        this.geresRepository = geresRepository;
        this.unidades = unidades;
    }

    public ItemAgendamento item(Long id) {
        ItemAgendamento item = itens.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Item de agendamento não encontrado."));
        exigirAtivo(item.isAtivo(), "O item de agendamento " + item.getCodigo() + " está inativo.");
        return item;
    }

    public Geres geres(Long id) {
        Geres geres = geresRepository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Geres não encontrada."));
        exigirAtivo(geres.isAtivo(), "A Geres " + geres.getNome() + " está inativa.");
        return geres;
    }

    public UnidadeExecutante unidade(Long id) {
        UnidadeExecutante unidade = unidades.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Unidade executante não encontrada."));
        exigirAtivo(unidade.isAtivo(), "A unidade executante " + unidade.getNome() + " está inativa.");
        return unidade;
    }

    private static void exigirAtivo(boolean ativo, String mensagem) {
        if (!ativo) {
            throw new RegraNegocioException(mensagem);
        }
    }
}
