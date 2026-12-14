package br.com.painelofertas.domain.oferta;

import br.com.painelofertas.domain.comum.Validacao;

/** Parcela das vagas de uma oferta destinada a uma Geres (RN06, RN07). */
public class CotaGeres {

    private final Long id;
    private final Long geresId;
    private int vagasOfertadas;
    private int vagasOcupadas;
    private int atendimentosRealizados;
    private int faltas;

    public CotaGeres(Long id, Long geresId, int vagasOfertadas, int vagasOcupadas,
                     int atendimentosRealizados, int faltas) {
        this.id = id;
        this.geresId = geresId;
        this.vagasOfertadas = vagasOfertadas;
        this.vagasOcupadas = vagasOcupadas;
        this.atendimentosRealizados = atendimentosRealizados;
        this.faltas = faltas;
    }

    static CotaGeres nova(Long geresId, int vagas) {
        Validacao.obrigatorio(geresId, "Geres da cota");
        Validacao.verdadeiro(vagas > 0, "As vagas ofertadas da cota devem ser maiores que zero.");
        return new CotaGeres(null, geresId, vagas, 0, 0, 0);
    }

    public int vagasLivres() {
        return vagasOfertadas - vagasOcupadas;
    }

    void registrarProducao(int ocupadas, int realizados, int faltasInformadas) {
        Validacao.naoNegativo(ocupadas, "Vagas ocupadas");
        Validacao.naoNegativo(realizados, "Atendimentos realizados");
        Validacao.naoNegativo(faltasInformadas, "Faltas");
        Validacao.verdadeiro(ocupadas <= vagasOfertadas,
                "As vagas ocupadas não podem passar das vagas ofertadas da cota.");
        Validacao.verdadeiro(realizados + faltasInformadas <= ocupadas,
                "Realizados mais faltas não podem passar das vagas ocupadas.");
        this.vagasOcupadas = ocupadas;
        this.atendimentosRealizados = realizados;
        this.faltas = faltasInformadas;
    }

    void reduzir(int quantidade) {
        Validacao.verdadeiro(quantidade > 0, "A quantidade remanejada deve ser maior que zero.");
        Validacao.verdadeiro(quantidade <= vagasLivres(),
                "A quantidade remanejada não pode passar das vagas livres da cota de origem ("
                        + vagasLivres() + ").");
        this.vagasOfertadas -= quantidade;
    }

    void acrescentar(int quantidade) {
        this.vagasOfertadas += quantidade;
    }

    public Long getId() { return id; }
    public Long getGeresId() { return geresId; }
    public int getVagasOfertadas() { return vagasOfertadas; }
    public int getVagasOcupadas() { return vagasOcupadas; }
    public int getAtendimentosRealizados() { return atendimentosRealizados; }
    public int getFaltas() { return faltas; }
}
