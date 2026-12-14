package br.com.painelofertas.application.usecase.parametros;

import br.com.painelofertas.domain.painel.ParametrosPainel;
import br.com.painelofertas.domain.painel.ParametrosPainelRepository;

/** UC11 — Configurar parâmetros do painel. */
public class ConfigurarParametrosPainelUseCase {

    private final ParametrosPainelRepository parametros;

    public ConfigurarParametrosPainelUseCase(ParametrosPainelRepository parametros) {
        this.parametros = parametros;
    }

    public ParametrosPainel consultar() {
        return parametros.obter();
    }

    public ParametrosPainel atualizar(ParametrosPainel novosParametros) {
        return parametros.salvar(novosParametros);
    }
}
