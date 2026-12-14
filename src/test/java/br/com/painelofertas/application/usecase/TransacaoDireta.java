package br.com.painelofertas.application.usecase;

import br.com.painelofertas.application.port.Transacao;

import java.util.function.Supplier;

/** Transação de teste: executa o trabalho na hora, sem banco. */
public class TransacaoDireta implements Transacao {

    @Override
    public <T> T executar(Supplier<T> trabalho) {
        return trabalho.get();
    }
}
