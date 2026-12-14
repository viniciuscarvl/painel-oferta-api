package br.com.painelofertas.application.usecase.oferta;

import br.com.painelofertas.application.port.Transacao;
import br.com.painelofertas.domain.comum.RecursoNaoEncontradoException;
import br.com.painelofertas.domain.oferta.OfertaVagas;
import br.com.painelofertas.domain.oferta.OfertaVagasRepository;

import java.util.List;

/** UC06 — Registrar ocupação e comparecimento. */
public class RegistrarProducaoOfertaUseCase {

    private final OfertaVagasRepository ofertas;
    private final Transacao transacao;

    public RegistrarProducaoOfertaUseCase(OfertaVagasRepository ofertas, Transacao transacao) {
        this.ofertas = ofertas;
        this.transacao = transacao;
    }

    public OfertaVagas executar(Long ofertaId, List<ProducaoCota> producao) {
        return transacao.executar(() -> {
            OfertaVagas oferta = ofertas.buscarPorId(ofertaId)
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Oferta de vagas não encontrada."));
            producao.forEach(cota -> oferta.registrarProducao(cota.geresId(), cota.ocupadas(), cota.realizados(),
                    cota.faltas()));
            return ofertas.salvar(oferta);
        });
    }
}
