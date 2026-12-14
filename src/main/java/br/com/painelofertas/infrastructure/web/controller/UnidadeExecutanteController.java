package br.com.painelofertas.infrastructure.web.controller;

import br.com.painelofertas.application.usecase.unidade.ManterUnidadeExecutanteUseCase;
import br.com.painelofertas.infrastructure.web.dto.CadastroDtos.UnidadeExecutanteRequest;
import br.com.painelofertas.infrastructure.web.dto.CadastroDtos.UnidadeExecutanteResponse;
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
@RequestMapping("/api/unidades-executantes")
@RequiredArgsConstructor
public class UnidadeExecutanteController {

    private final ManterUnidadeExecutanteUseCase manterUnidade;

    @GetMapping
    public List<UnidadeExecutanteResponse> listar(@RequestParam(required = false) String busca,
                                                  @RequestParam(required = false) Boolean ativo,
                                                  @RequestParam(required = false) Long geresId) {
        return manterUnidade.listar(busca, ativo, geresId).stream().map(UnidadeExecutanteResponse::de).toList();
    }

    @GetMapping("/{id}")
    public UnidadeExecutanteResponse buscar(@PathVariable Long id) {
        return UnidadeExecutanteResponse.de(manterUnidade.buscar(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UnidadeExecutanteResponse cadastrar(@Valid @RequestBody UnidadeExecutanteRequest requisicao) {
        return UnidadeExecutanteResponse.de(manterUnidade.cadastrar(requisicao.paraDados()));
    }

    @PutMapping("/{id}")
    public UnidadeExecutanteResponse atualizar(@PathVariable Long id,
                                               @Valid @RequestBody UnidadeExecutanteRequest requisicao) {
        return UnidadeExecutanteResponse.de(manterUnidade.atualizar(id, requisicao.paraDados()));
    }

    @PatchMapping("/{id}/inativar")
    public UnidadeExecutanteResponse inativar(@PathVariable Long id) {
        return UnidadeExecutanteResponse.de(manterUnidade.inativar(id));
    }

    @PatchMapping("/{id}/ativar")
    public UnidadeExecutanteResponse ativar(@PathVariable Long id) {
        return UnidadeExecutanteResponse.de(manterUnidade.ativar(id));
    }
}
