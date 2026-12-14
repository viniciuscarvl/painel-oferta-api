package br.com.painelofertas.application.usecase.item;

import br.com.painelofertas.domain.item.TipoItem;

public record DadosItemAgendamento(String codigo, String nome, TipoItem tipo) {
}
