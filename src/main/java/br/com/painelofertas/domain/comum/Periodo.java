package br.com.painelofertas.domain.comum;

import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/** Intervalo fechado de competências mensais. */
public record Periodo(YearMonth inicio, YearMonth fim) {

    public Periodo {
        Validacao.obrigatorio(inicio, "Competência inicial");
        Validacao.obrigatorio(fim, "Competência final");
        if (fim.isBefore(inicio)) {
            YearMonth troca = inicio;
            inicio = fim;
            fim = troca;
        }
    }

    public static Periodo de(YearMonth inicio, YearMonth fim) {
        return new Periodo(inicio, fim);
    }

    public static Periodo unico(YearMonth competencia) {
        return new Periodo(competencia, competencia);
    }

    public int quantidadeMeses() {
        return (int) ChronoUnit.MONTHS.between(inicio, fim) + 1;
    }

    public List<YearMonth> competencias() {
        List<YearMonth> lista = new ArrayList<>();
        for (YearMonth atual = inicio; !atual.isAfter(fim); atual = atual.plusMonths(1)) {
            lista.add(atual);
        }
        return lista;
    }
}
