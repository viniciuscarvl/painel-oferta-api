package br.com.painelofertas.application.usecase.fila;

import java.time.YearMonth;

public record DadosMovimentoFila(YearMonth competencia, Long itemId, Long geresId, int filaAtual, int entradas,
                                 int saidas) {
}
