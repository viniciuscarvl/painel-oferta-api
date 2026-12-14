package br.com.painelofertas.infrastructure.persistence.mapper;

import java.time.LocalDate;
import java.time.YearMonth;

/** A competência é gravada como o primeiro dia do mês. */
public final class CompetenciaMapper {

    private CompetenciaMapper() {
    }

    public static LocalDate paraData(YearMonth competencia) {
        return competencia == null ? null : competencia.atDay(1);
    }

    public static YearMonth paraCompetencia(LocalDate data) {
        return data == null ? null : YearMonth.from(data);
    }
}
