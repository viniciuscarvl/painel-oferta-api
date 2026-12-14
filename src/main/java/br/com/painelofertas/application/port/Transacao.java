package br.com.painelofertas.application.port;

import java.util.function.Supplier;

/** Demarca uma unidade atômica de trabalho sem prender os casos de uso a um framework. */
public interface Transacao {

    <T> T executar(Supplier<T> trabalho);

    default void executar(Runnable trabalho) {
        executar(() -> {
            trabalho.run();
            return null;
        });
    }
}
