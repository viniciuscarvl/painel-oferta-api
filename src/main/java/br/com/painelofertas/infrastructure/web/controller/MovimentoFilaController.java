package br.com.painelofertas.infrastructure.web.controller;

import br.com.painelofertas.application.usecase.fila.RegistrarMovimentoFilaUseCase;
import br.com.painelofertas.infrastructure.web.dto.OfertaDtos.MovimentoFilaRequest;
import br.com.painelofertas.infrastructure.web.dto.OfertaDtos.MovimentoFilaResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/api/movimentos-fila")
@RequiredArgsConstructor
public class MovimentoFilaController {

    private final RegistrarMovimentoFilaUseCase registrarMovimento;

    @GetMapping
    public List<MovimentoFilaResponse> listar(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") YearMonth competencia,
            @RequestParam(required = false) Long geresId,
            @RequestParam(required = false) Long itemId) {
        return registrarMovimento.listar(competencia, geresId, itemId).stream()
                .map(MovimentoFilaResponse::de)
                .toList();
    }

    @PutMapping
    public MovimentoFilaResponse registrar(@Valid @RequestBody MovimentoFilaRequest requisicao) {
        return MovimentoFilaResponse.de(registrarMovimento.registrar(requisicao.paraDados()));
    }
}
