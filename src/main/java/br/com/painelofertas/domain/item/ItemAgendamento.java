package br.com.painelofertas.domain.item;

import br.com.painelofertas.domain.comum.Validacao;

/** Consulta ou exame especializado ofertado pela rede (RN01). */
public class ItemAgendamento {

    private static final int TAMANHO_CODIGO = 20;
    private static final int TAMANHO_NOME = 150;

    private final Long id;
    private String codigo;
    private String nome;
    private TipoItem tipo;
    private boolean ativo;

    public ItemAgendamento(Long id, String codigo, String nome, TipoItem tipo, boolean ativo) {
        this.id = id;
        this.codigo = codigo;
        this.nome = nome;
        this.tipo = tipo;
        this.ativo = ativo;
    }

    public static ItemAgendamento novo(String codigo, String nome, TipoItem tipo) {
        ItemAgendamento item = new ItemAgendamento(null, null, null, null, true);
        item.atualizar(codigo, nome, tipo);
        return item;
    }

    public void atualizar(String codigo, String nome, TipoItem tipo) {
        this.codigo = Validacao.textoObrigatorio(codigo, "Código", TAMANHO_CODIGO).toUpperCase();
        this.nome = Validacao.textoObrigatorio(nome, "Nome", TAMANHO_NOME);
        this.tipo = Validacao.obrigatorio(tipo, "Tipo");
    }

    public void ativar() {
        this.ativo = true;
    }

    public void inativar() {
        this.ativo = false;
    }

    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public TipoItem getTipo() { return tipo; }
    public boolean isAtivo() { return ativo; }
}
