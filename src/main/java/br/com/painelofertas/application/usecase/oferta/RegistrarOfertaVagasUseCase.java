package br.com.painelofertas.application.usecase.oferta;

import br.com.painelofertas.application.port.Transacao;
import br.com.painelofertas.application.usecase.comum.CadastrosAtivos;
import br.com.painelofertas.domain.comum.RecursoNaoEncontradoException;
import br.com.painelofertas.domain.comum.RegraNegocioException;
import br.com.painelofertas.domain.oferta.OfertaVagas;
import br.com.painelofertas.domain.oferta.OfertaVagasRepository;

import java.time.YearMonth;
import java.util.List;

/** UC05 — Registrar oferta de vagas. */
public class RegistrarOfertaVagasUseCase {

    private final OfertaVagasRepository ofertas;
    private final CadastrosAtivos cadastros;
    private final Transacao transacao;

    public RegistrarOfertaVagasUseCase(OfertaVagasRepository ofertas, CadastrosAtivos cadastros,
                                       Transacao transacao) {
        this.ofertas = ofertas;
        this.cadastros = cadastros;
        this.transacao = transacao;
    }

    public OfertaVagas registrar(NovaOferta dados) {
        return transacao.executar(() -> {
            cadastros.item(dados.itemId());
            cadastros.unidade(dados.unidadeId());
            if (ofertas.existe(dados.competencia(), dados.itemId(), dados.unidadeId())) {
                throw new RegraNegocioException(
                        "Já existe oferta deste item nesta unidade para a competência informada.");
            }
            OfertaVagas oferta = OfertaVagas.nova(dados.competencia(), dados.itemId(), dados.unidadeId());
            List<NovaOferta.NovaCota> cotas = dados.cotas() == null ? List.of() : dados.cotas();
            for (NovaOferta.NovaCota cota : cotas) {
                cadastros.geres(cota.geresId());
                oferta.adicionarCota(cota.geresId(), cota.vagas());
            }
            oferta.validarCotas();
            return ofertas.salvar(oferta);
        });
    }

    public List<OfertaVagas> listar(YearMonth competencia, Long itemId, Long unidadeId) {
        return ofertas.listar(competencia, itemId, unidadeId);
    }

    public OfertaVagas buscar(Long id) {
        return ofertas.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Oferta de vagas não encontrada."));
    }

    public void excluir(Long id) {
        transacao.executar(() -> {
            OfertaVagas oferta = buscar(id);
            if (oferta.possuiOcupacao()) {
                throw new RegraNegocioException("A oferta já tem vagas ocupadas e não pode ser excluída.");
            }
            ofertas.excluir(id);
        });
    }
}
