package br.com.painelofertas.infrastructure.web.controller;

import br.com.painelofertas.application.usecase.oferta.RegistrarOfertaVagasUseCase;
import br.com.painelofertas.application.usecase.oferta.RegistrarProducaoOfertaUseCase;
import br.com.painelofertas.application.usecase.oferta.RemanejarCotaUseCase;
import br.com.painelofertas.infrastructure.web.dto.OfertaDtos.NovaOfertaRequest;
import br.com.painelofertas.infrastructure.web.dto.OfertaDtos.OfertaResponse;
import br.com.painelofertas.infrastructure.web.dto.OfertaDtos.ProducaoRequest;
import br.com.painelofertas.infrastructure.web.dto.OfertaDtos.RemanejamentoRequest;
import br.com.painelofertas.infrastructure.web.dto.OfertaDtos.RemanejamentoResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/api/ofertas")
@RequiredArgsConstructor
public class OfertaVagasController {

    private final RegistrarOfertaVagasUseCase registrarOferta;
    private final RegistrarProducaoOfertaUseCase registrarProducao;
    private final RemanejarCotaUseCase remanejarCota;

    @GetMapping
    public List<OfertaResponse> listar(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") YearMonth competencia,
            @RequestParam(required = false) Long itemId,
            @RequestParam(required = false) Long unidadeId) {
        return registrarOferta.listar(competencia, itemId, unidadeId).stream().map(OfertaResponse::de).toList();
    }

    @GetMapping("/{id}")
    public OfertaResponse buscar(@PathVariable Long id) {
        return OfertaResponse.de(registrarOferta.buscar(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OfertaResponse registrar(@Valid @RequestBody NovaOfertaRequest requisicao) {
        return OfertaResponse.de(registrarOferta.registrar(requisicao.paraDados()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        registrarOferta.excluir(id);
    }

    @PutMapping("/{id}/producao")
    public OfertaResponse registrarProducao(@PathVariable Long id, @Valid @RequestBody ProducaoRequest requisicao) {
        return OfertaResponse.de(registrarProducao.executar(id, requisicao.paraDados()));
    }

    @PostMapping("/{id}/remanejamentos")
    @ResponseStatus(HttpStatus.CREATED)
    public RemanejamentoResponse remanejar(@PathVariable Long id,
                                           @Valid @RequestBody RemanejamentoRequest requisicao) {
        return RemanejamentoResponse.de(remanejarCota.executar(id, requisicao.paraDados()));
    }
}
