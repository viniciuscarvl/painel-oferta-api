package br.com.painelofertas.infrastructure.web.controller;

import br.com.painelofertas.application.usecase.geres.ManterGeresUseCase;
import br.com.painelofertas.infrastructure.web.dto.CadastroDtos.GeresRequest;
import br.com.painelofertas.infrastructure.web.dto.CadastroDtos.GeresResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/geres")
@RequiredArgsConstructor
public class GeresController {

    private final ManterGeresUseCase manterGeres;

    @GetMapping
    public List<GeresResponse> listar(@RequestParam(required = false) String busca,
                                      @RequestParam(required = false) Boolean ativo) {
        return manterGeres.listar(busca, ativo).stream().map(GeresResponse::de).toList();
    }

    @GetMapping("/{id}")
    public GeresResponse buscar(@PathVariable Long id) {
        return GeresResponse.de(manterGeres.buscar(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GeresResponse cadastrar(@Valid @RequestBody GeresRequest requisicao) {
        return GeresResponse.de(manterGeres.cadastrar(requisicao.paraDados()));
    }

    @PutMapping("/{id}")
    public GeresResponse atualizar(@PathVariable Long id, @Valid @RequestBody GeresRequest requisicao) {
        return GeresResponse.de(manterGeres.atualizar(id, requisicao.paraDados()));
    }

    @PatchMapping("/{id}/inativar")
    public GeresResponse inativar(@PathVariable Long id) {
        return GeresResponse.de(manterGeres.inativar(id));
    }

    @PatchMapping("/{id}/ativar")
    public GeresResponse ativar(@PathVariable Long id) {
        return GeresResponse.de(manterGeres.ativar(id));
    }
}
