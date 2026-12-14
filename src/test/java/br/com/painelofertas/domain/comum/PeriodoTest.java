package br.com.painelofertas.domain.comum;

import org.junit.jupiter.api.Test;

import java.time.YearMonth;

import static org.assertj.core.api.Assertions.assertThat;

class PeriodoTest {

    @Test
    void contaOsMesesInclusive() {
        assertThat(Periodo.de(YearMonth.of(2026, 1), YearMonth.of(2026, 4)).quantidadeMeses()).isEqualTo(4);
    }

    @Test
    void trocaAsDatasQuandoOFimVemAntes() {
        Periodo periodo = Periodo.de(YearMonth.of(2026, 4), YearMonth.of(2026, 2));

        assertThat(periodo.inicio()).isEqualTo(YearMonth.of(2026, 2));
        assertThat(periodo.fim()).isEqualTo(YearMonth.of(2026, 4));
    }
}
