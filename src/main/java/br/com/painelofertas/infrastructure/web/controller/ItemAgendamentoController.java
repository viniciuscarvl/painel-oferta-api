package br.com.painelofertas.infrastructure.web.controller;

import br.com.painelofertas.application.usecase.item.ManterItemAgendamentoUseCase;
import br.com.painelofertas.infrastructure.web.dto.CadastroDtos.ItemAgendamentoRequest;
import br.com.painelofertas.infrastructure.web.dto.CadastroDtos.ItemAgendamentoResponse;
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
@RequestMapping("/api/itens-agendamento")
@RequiredArgsConstructor
public class ItemAgendamentoController {

    private final ManterItemAgendamentoUseCase manterItem;

    @GetMapping
    public List<ItemAgendamentoResponse> listar(@RequestParam(required = false) String busca,
                                                @RequestParam(required = false) Boolean ativo) {
        return manterItem.listar(busca, ativo).stream().map(ItemAgendamentoResponse::de).toList();
    }

    @GetMapping("/{id}")
    public ItemAgendamentoResponse buscar(@PathVariable Long id) {
        return ItemAgendamentoResponse.de(manterItem.buscar(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ItemAgendamentoResponse cadastrar(@Valid @RequestBody ItemAgendamentoRequest requisicao) {
        return ItemAgendamentoResponse.de(manterItem.cadastrar(requisicao.paraDados()));
    }

    @PutMapping("/{id}")
    public ItemAgendamentoResponse atualizar(@PathVariable Long id,
                                             @Valid @RequestBody ItemAgendamentoRequest requisicao) {
        return ItemAgendamentoResponse.de(manterItem.atualizar(id, requisicao.paraDados()));
    }

    @PatchMapping("/{id}/inativar")
    public ItemAgendamentoResponse inativar(@PathVariable Long id) {
        return ItemAgendamentoResponse.de(manterItem.inativar(id));
    }

    @PatchMapping("/{id}/ativar")
    public ItemAgendamentoResponse ativar(@PathVariable Long id) {
        return ItemAgendamentoResponse.de(manterItem.ativar(id));
    }
}
