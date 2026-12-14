package br.com.painelofertas.domain.comum;

/** Verificações reutilizadas pelas entidades do domínio. */
public final class Validacao {

    private Validacao() {
    }

    public static String textoObrigatorio(String valor, String campo, int tamanhoMaximo) {
        if (valor == null || valor.isBlank()) {
            throw new RegraNegocioException(campo + " é obrigatório.");
        }
        String limpo = valor.trim();
        if (limpo.length() > tamanhoMaximo) {
            throw new RegraNegocioException(campo + " deve ter até " + tamanhoMaximo + " caracteres.");
        }
        return limpo;
    }

    public static <T> T obrigatorio(T valor, String campo) {
        if (valor == null) {
            throw new RegraNegocioException(campo + " é obrigatório.");
        }
        return valor;
    }

    public static int naoNegativo(int valor, String campo) {
        if (valor < 0) {
            throw new RegraNegocioException(campo + " não pode ser negativo.");
        }
        return valor;
    }

    public static void verdadeiro(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new RegraNegocioException(mensagem);
        }
    }
}
