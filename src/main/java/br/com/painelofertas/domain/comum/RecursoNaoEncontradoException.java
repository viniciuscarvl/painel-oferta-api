package br.com.painelofertas.domain.comum;

/** O registro solicitado não existe. */
public class RecursoNaoEncontradoException extends DominioException {

    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
