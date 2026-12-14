package br.com.painelofertas.domain.unidade;

import br.com.painelofertas.domain.comum.Validacao;

/** Estabelecimento que realiza consultas e exames (RN03). */
public class UnidadeExecutante {

    private static final String PADRAO_CNES = "\\d{7}";
    private static final int TAMANHO_NOME = 150;
    private static final int TAMANHO_MUNICIPIO = 100;

    private final Long id;
    private String cnes;
    private String nome;
    private String municipio;
    private NivelUnidade nivel;
    private Long geresId;
    private boolean ativo;

    public UnidadeExecutante(Long id, String cnes, String nome, String municipio, NivelUnidade nivel,
                             Long geresId, boolean ativo) {
        this.id = id;
        this.cnes = cnes;
        this.nome = nome;
        this.municipio = municipio;
        this.nivel = nivel;
        this.geresId = geresId;
        this.ativo = ativo;
    }

    public static UnidadeExecutante nova(String cnes, String nome, String municipio, NivelUnidade nivel,
                                         Long geresId) {
        UnidadeExecutante unidade = new UnidadeExecutante(null, null, null, null, null, null, true);
        unidade.atualizar(cnes, nome, municipio, nivel, geresId);
        return unidade;
    }

    public void atualizar(String cnes, String nome, String municipio, NivelUnidade nivel, Long geresId) {
        String cnesLimpo = Validacao.textoObrigatorio(cnes, "CNES", 7);
        Validacao.verdadeiro(cnesLimpo.matches(PADRAO_CNES), "O CNES deve ter exatamente 7 dígitos.");
        this.cnes = cnesLimpo;
        this.nome = Validacao.textoObrigatorio(nome, "Nome", TAMANHO_NOME);
        this.municipio = Validacao.textoObrigatorio(municipio, "Município", TAMANHO_MUNICIPIO);
        this.nivel = Validacao.obrigatorio(nivel, "Nível");
        this.geresId = Validacao.obrigatorio(geresId, "Geres");
    }

    public void ativar() {
        this.ativo = true;
    }

    public void inativar() {
        this.ativo = false;
    }

    public Long getId() { return id; }
    public String getCnes() { return cnes; }
    public String getNome() { return nome; }
    public String getMunicipio() { return municipio; }
    public NivelUnidade getNivel() { return nivel; }
    public Long getGeresId() { return geresId; }
    public boolean isAtivo() { return ativo; }
}
