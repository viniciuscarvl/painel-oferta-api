package br.com.painelofertas.application.usecase.oferta;

import java.time.YearMonth;
import java.util.List;

public record NovaOferta(YearMonth competencia, Long itemId, Long unidadeId, List<NovaCota> cotas) {

    public record NovaCota(Long geresId, int vagas) {
    }
}
