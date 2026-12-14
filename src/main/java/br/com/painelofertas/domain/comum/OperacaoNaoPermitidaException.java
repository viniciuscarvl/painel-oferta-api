package br.com.painelofertas.domain.comum;

/** O usuário não tem permissão para a operação sobre este dado. */
public class OperacaoNaoPermitidaException extends DominioException {

    public OperacaoNaoPermitidaException(String mensagem) {
        super(mensagem);
    }
}
