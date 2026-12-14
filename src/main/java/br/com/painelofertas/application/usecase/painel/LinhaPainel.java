package br.com.painelofertas.application.usecase.painel;

import br.com.painelofertas.domain.painel.IndicadoresItem;

public record LinhaPainel(Long itemId, String codigo, String nome, IndicadoresItem indicadores) {
}
