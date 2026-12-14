package br.com.painelofertas.domain.comum;

/** Uma regra de negócio foi violada pelos dados informados. */
public class RegraNegocioException extends DominioException {

    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
