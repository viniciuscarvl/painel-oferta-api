package br.com.painelofertas.domain.painel;

/**
 * Totais de um item no período (RN13). Os valores são somas; a fila é a da competência final.
 */
public record DadosConsolidados(int meses, long vagasOfertadas, long vagasOcupadas, long faltas, long realizados,
                                long entradas, long saidas, long filaAtual) {

    public static DadosConsolidados vazio(int meses) {
        return new DadosConsolidados(meses, 0, 0, 0, 0, 0, 0, 0);
    }
}
