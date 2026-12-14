package br.com.painelofertas.infrastructure.web.controller;

import br.com.painelofertas.application.usecase.oferta.RemanejarCotaUseCase;
import br.com.painelofertas.infrastructure.web.dto.OfertaDtos.RemanejamentoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/api/remanejamentos")
@RequiredArgsConstructor
public class RemanejamentoController {

    private final RemanejarCotaUseCase remanejarCota;

    @GetMapping
    public List<RemanejamentoResponse> listar(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") YearMonth competencia,
            @RequestParam(required = false) Long ofertaId) {
        return remanejarCota.listar(competencia, ofertaId).stream().map(RemanejamentoResponse::de).toList();
    }
}
