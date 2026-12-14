package br.com.painelofertas.infrastructure.web.controller;

import br.com.painelofertas.application.usecase.parametros.ConfigurarParametrosPainelUseCase;
import br.com.painelofertas.infrastructure.web.dto.PainelDtos.ParametrosPainelDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/parametros")
@RequiredArgsConstructor
public class ParametrosPainelController {

    private final ConfigurarParametrosPainelUseCase configurarParametros;

    @GetMapping
    public ParametrosPainelDto consultar() {
        return ParametrosPainelDto.de(configurarParametros.consultar());
    }

    @PutMapping
    public ParametrosPainelDto atualizar(@Valid @RequestBody ParametrosPainelDto requisicao) {
        return ParametrosPainelDto.de(configurarParametros.atualizar(requisicao.paraDominio()));
    }
}
