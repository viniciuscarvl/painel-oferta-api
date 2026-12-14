package br.com.painelofertas.application.usecase.unidade;

import br.com.painelofertas.domain.unidade.NivelUnidade;

public record DadosUnidadeExecutante(String cnes, String nome, String municipio, NivelUnidade nivel,
                                     Long geresId) {
}
