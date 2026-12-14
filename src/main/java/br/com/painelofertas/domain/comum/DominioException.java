package br.com.painelofertas.domain.comum;

/** Exceção base das violações detectadas pelo domínio. */
public abstract class DominioException extends RuntimeException {

    protected DominioException(String mensagem) {
        super(mensagem);
    }
}
