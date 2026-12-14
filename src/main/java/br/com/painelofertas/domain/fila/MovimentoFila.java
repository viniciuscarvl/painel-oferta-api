package br.com.painelofertas.domain.fila;

import br.com.painelofertas.domain.comum.Validacao;

import java.time.YearMonth;

/** Situação da fila de um item em uma Geres e competência (RN09). */
public class MovimentoFila {

    private final Long id;
    private final YearMonth competencia;
    private final Long itemId;
    private final Long geresId;
    private int filaAtual;
    private int entradas;
    private int saidas;

    public MovimentoFila(Long id, YearMonth competencia, Long itemId, Long geresId, int filaAtual, int entradas,
                         int saidas) {
        this.id = id;
        this.competencia = competencia;
        this.itemId = itemId;
        this.geresId = geresId;
        this.filaAtual = filaAtual;
        this.entradas = entradas;
        this.saidas = saidas;
    }

    public static MovimentoFila novo(YearMonth competencia, Long itemId, Long geresId, int filaAtual,
                                     int entradas, int saidas) {
        Validacao.obrigatorio(competencia, "Competência");
        Validacao.obrigatorio(itemId, "Item de agendamento");
        Validacao.obrigatorio(geresId, "Geres");
        MovimentoFila movimento = new MovimentoFila(null, competencia, itemId, geresId, 0, 0, 0);
        movimento.atualizar(filaAtual, entradas, saidas);
        return movimento;
    }

    public void atualizar(int filaAtual, int entradas, int saidas) {
        this.filaAtual = Validacao.naoNegativo(filaAtual, "Fila atual");
        this.entradas = Validacao.naoNegativo(entradas, "Entradas");
        this.saidas = Validacao.naoNegativo(saidas, "Saídas");
    }

    public Long getId() { return id; }
    public YearMonth getCompetencia() { return competencia; }
    public Long getItemId() { return itemId; }
    public Long getGeresId() { return geresId; }
    public int getFilaAtual() { return filaAtual; }
    public int getEntradas() { return entradas; }
    public int getSaidas() { return saidas; }
}
