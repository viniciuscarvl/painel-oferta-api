package br.com.painelofertas.domain.geres;

import br.com.painelofertas.domain.comum.Validacao;

/** Gerência Regional de Saúde (RN02). */
public class Geres {

    private static final int NUMERO_MINIMO = 1;
    private static final int NUMERO_MAXIMO = 99;
    private static final int TAMANHO_TEXTO = 100;

    private final Long id;
    private int numero;
    private String nome;
    private String municipioSede;
    private boolean ativo;

    public Geres(Long id, int numero, String nome, String municipioSede, boolean ativo) {
        this.id = id;
        this.numero = numero;
        this.nome = nome;
        this.municipioSede = municipioSede;
        this.ativo = ativo;
    }

    public static Geres nova(Integer numero, String nome, String municipioSede) {
        Geres geres = new Geres(null, 0, null, null, true);
        geres.atualizar(numero, nome, municipioSede);
        return geres;
    }

    public void atualizar(Integer numero, String nome, String municipioSede) {
        Validacao.obrigatorio(numero, "Número");
        Validacao.verdadeiro(numero >= NUMERO_MINIMO && numero <= NUMERO_MAXIMO,
                "O número da Geres deve estar entre 1 e 99.");
        this.numero = numero;
        this.nome = Validacao.textoObrigatorio(nome, "Nome", TAMANHO_TEXTO);
        this.municipioSede = Validacao.textoObrigatorio(municipioSede, "Município sede", TAMANHO_TEXTO);
    }

    public void ativar() {
        this.ativo = true;
    }

    public void inativar() {
        this.ativo = false;
    }

    public Long getId() { return id; }
    public int getNumero() { return numero; }
    public String getNome() { return nome; }
    public String getMunicipioSede() { return municipioSede; }
    public boolean isAtivo() { return ativo; }
}
