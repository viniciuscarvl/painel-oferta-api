package br.com.painelofertas.application.usecase.fila;

import br.com.painelofertas.application.port.ContextoUsuario;
import br.com.painelofertas.application.port.Transacao;
import br.com.painelofertas.application.usecase.comum.CadastrosAtivos;
import br.com.painelofertas.domain.comum.OperacaoNaoPermitidaException;
import br.com.painelofertas.domain.fila.MovimentoFila;
import br.com.painelofertas.domain.fila.MovimentoFilaRepository;

import java.time.YearMonth;
import java.util.List;

/** UC07 — Registrar movimento da fila (cria ou substitui o registro da competência). */
public class RegistrarMovimentoFilaUseCase {

    private final MovimentoFilaRepository movimentos;
    private final CadastrosAtivos cadastros;
    private final ContextoUsuario contextoUsuario;
    private final Transacao transacao;

    public RegistrarMovimentoFilaUseCase(MovimentoFilaRepository movimentos, CadastrosAtivos cadastros,
                                         ContextoUsuario contextoUsuario, Transacao transacao) {
        this.movimentos = movimentos;
        this.cadastros = cadastros;
        this.contextoUsuario = contextoUsuario;
        this.transacao = transacao;
    }

    public MovimentoFila registrar(DadosMovimentoFila dados) {
        if (!contextoUsuario.usuarioAtual().podeRegistrarFilaDa(dados.geresId())) {
            throw new OperacaoNaoPermitidaException("Você só pode registrar a fila da sua Geres.");
        }
        return transacao.executar(() -> {
            cadastros.item(dados.itemId());
            cadastros.geres(dados.geresId());
            MovimentoFila movimento = movimentos.buscar(dados.competencia(), dados.itemId(), dados.geresId())
                    .map(existente -> {
                        existente.atualizar(dados.filaAtual(), dados.entradas(), dados.saidas());
                        return existente;
                    })
                    .orElseGet(() -> MovimentoFila.novo(dados.competencia(), dados.itemId(), dados.geresId(),
                            dados.filaAtual(), dados.entradas(), dados.saidas()));
            return movimentos.salvar(movimento);
        });
    }

    public List<MovimentoFila> listar(YearMonth competencia, Long geresId, Long itemId) {
        return movimentos.listar(competencia, geresId, itemId);
    }
}
