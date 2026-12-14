package br.com.painelofertas.infrastructure.persistence.adapter;

import java.util.Locale;

/** Monta o padrão LIKE usado nas buscas textuais das listagens. */
final class Pesquisa {

    private Pesquisa() {
    }

    static String padrao(String busca) {
        if (busca == null || busca.isBlank()) {
            return null;
        }
        return "%" + busca.trim().toLowerCase(Locale.ROOT) + "%";
    }
}
