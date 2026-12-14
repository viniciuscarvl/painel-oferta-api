package br.com.painelofertas.application.usecase.oferta;

import br.com.painelofertas.application.port.ContextoUsuario;
import br.com.painelofertas.application.port.Transacao;
import br.com.painelofertas.application.usecase.comum.CadastrosAtivos;
import br.com.painelofertas.domain.comum.RecursoNaoEncontradoException;
import br.com.painelofertas.domain.oferta.OfertaVagas;
import br.com.painelofertas.domain.oferta.OfertaVagasRepository;
import br.com.painelofertas.domain.oferta.Remanejamento;
import br.com.painelofertas.domain.oferta.RemanejamentoRepository;
import br.com.painelofertas.domain.usuario.Usuario;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

/** UC08 — Remanejar cotas entre Geres. */
public class RemanejarCotaUseCase {

    private final OfertaVagasRepository ofertas;
    private final RemanejamentoRepository remanejamentos;
    private final CadastrosAtivos cadastros;
    private final ContextoUsuario contextoUsuario;
    private final Transacao transacao;
    private final Clock relogio;

    public RemanejarCotaUseCase(OfertaVagasRepository ofertas, RemanejamentoRepository remanejamentos,
                                CadastrosAtivos cadastros, ContextoUsuario contextoUsuario, Transacao transacao,
                                Clock relogio) {
        this.ofertas = ofertas;
        this.remanejamentos = remanejamentos;
        this.cadastros = cadastros;
        this.contextoUsuario = contextoUsuario;
        this.transacao = transacao;
        this.relogio = relogio;
    }

    public Remanejamento executar(Long ofertaId, DadosRemanejamento dados) {
        Usuario usuario = contextoUsuario.usuarioAtual();
        return transacao.executar(() -> {
            OfertaVagas oferta = ofertas.buscarPorId(ofertaId)
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Oferta de vagas não encontrada."));
            Remanejamento remanejamento = Remanejamento.registrar(ofertaId, dados.geresOrigemId(),
                    dados.geresDestinoId(), dados.quantidade(), dados.justificativa(), usuario.id(),
                    usuario.nome(), LocalDateTime.now(relogio));
            if (dados.geresDestinoId() != null) {
                cadastros.geres(dados.geresDestinoId());
            }
            oferta.remanejar(dados.geresOrigemId(), dados.geresDestinoId(), dados.quantidade());
            ofertas.salvar(oferta);
            return remanejamentos.salvar(remanejamento);
        });
    }

    public List<Remanejamento> listar(YearMonth competencia, Long ofertaId) {
        return remanejamentos.listar(competencia, ofertaId);
    }
}
