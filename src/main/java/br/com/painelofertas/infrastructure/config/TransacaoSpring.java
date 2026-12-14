package br.com.painelofertas.infrastructure.config;

import br.com.painelofertas.application.port.Transacao;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.function.Supplier;

@Component
@RequiredArgsConstructor
public class TransacaoSpring implements Transacao {

    private final TransactionTemplate transactionTemplate;

    @Override
    public <T> T executar(Supplier<T> trabalho) {
        return transactionTemplate.execute(status -> trabalho.get());
    }
}
