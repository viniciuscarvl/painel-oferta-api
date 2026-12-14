package br.com.painelofertas.infrastructure.web.dto;

import br.com.painelofertas.application.port.ConsultaConsolidadaPort.OfertaGeres;
import br.com.painelofertas.application.port.ConsultaConsolidadaPort.OfertaUnidade;
import br.com.painelofertas.application.port.ConsultaConsolidadaPort.PontoSerie;
import br.com.painelofertas.application.usecase.painel.DetalhamentoItem;
import br.com.painelofertas.application.usecase.painel.LinhaPainel;
import br.com.painelofertas.application.usecase.painel.PainelResultado;
import br.com.painelofertas.domain.painel.Classificacao;
import br.com.painelofertas.domain.painel.DiagnosticoAssistencial;
import br.com.painelofertas.domain.painel.IndicadoresItem;
import br.com.painelofertas.domain.painel.ParametrosPainel;
import jakarta.validation.constraints.NotNull;

import java.time.YearMonth;
import java.util.List;
import java.util.Map;

public final class PainelDtos {

    private PainelDtos() {
    }

    /** Indicadores de um item; valores nulos significam infinito ou indefinido. */
    public record IndicadoresResponse(double oferta, double ocupacao, double demandaMensal, long filaAtual,
                                      double percentualOcupacao, double perdaPrimaria, double perdaSecundaria,
                                      double cobertura, double pressaoFila, Double ofertaVsFila,
                                      double scoreRisco, Classificacao classificacao, double vagasLivres,
                                      Double mesesParaZerarFila, DiagnosticoAssistencial diagnostico,
                                      double crescimentoMensal, Double prazoRealista, double mediaEntradas,
                                      double mediaSaidas) {

        public static IndicadoresResponse de(IndicadoresItem i) {
            return new IndicadoresResponse(i.oferta(), i.ocupacao(), i.demandaMensal(), i.filaAtual(),
                    i.percentualOcupacao(), i.perdaPrimaria(), i.perdaSecundaria(), i.cobertura(), i.pressaoFila(),
                    i.ofertaVsFila(), i.scoreRisco(), i.classificacao(), i.vagasLivres(), i.mesesParaZerarFila(),
                    i.diagnostico(), i.crescimentoMensal(), i.prazoRealista(), i.mediaEntradas(), i.mediaSaidas());
        }
    }

    public record LinhaPainelResponse(Long itemId, String codigo, String nome, IndicadoresResponse indicadores) {

        static LinhaPainelResponse de(LinhaPainel linha) {
            return new LinhaPainelResponse(linha.itemId(), linha.codigo(), linha.nome(),
                    IndicadoresResponse.de(linha.indicadores()));
        }
    }

    public record ParametrosPainelDto(@NotNull Double ocupacaoMinima, @NotNull Double coberturaMaximaEquilibrio,
                                      @NotNull Double coberturaMinimaRiscoVazio,
                                      @NotNull Double pesoInsuficienciaOferta, @NotNull Double limiteVerde,
                                      @NotNull Double limiteAmarelo, @NotNull Double limiteLaranja) {

        public static ParametrosPainelDto de(ParametrosPainel p) {
            return new ParametrosPainelDto(p.ocupacaoMinima(), p.coberturaMaximaEquilibrio(),
                    p.coberturaMinimaRiscoVazio(), p.pesoInsuficienciaOferta(), p.limiteVerde(), p.limiteAmarelo(),
                    p.limiteLaranja());
        }

        public ParametrosPainel paraDominio() {
            return new ParametrosPainel(ocupacaoMinima, coberturaMaximaEquilibrio, coberturaMinimaRiscoVazio,
                    pesoInsuficienciaOferta, limiteVerde, limiteAmarelo, limiteLaranja);
        }
    }

    public record PainelResponse(YearMonth inicio, YearMonth fim, int meses, ParametrosPainelDto parametros,
                                 Map<Classificacao, Long> resumo, List<LinhaPainelResponse> linhas) {

        public static PainelResponse de(PainelResultado resultado) {
            return new PainelResponse(resultado.periodo().inicio(), resultado.periodo().fim(),
                    resultado.periodo().quantidadeMeses(), ParametrosPainelDto.de(resultado.parametros()),
                    resultado.resumo(), resultado.linhas().stream().map(LinhaPainelResponse::de).toList());
        }
    }

    public record DemandaGeresResponse(Long geresId, long filaAtual, double mediaEntradas, double mediaSaidas) {
    }

    public record OfertaUnidadeResponse(Long unidadeId, long ofertadas, long ocupadas, double percentualOcupacao) {

        static OfertaUnidadeResponse de(OfertaUnidade o) {
            return new OfertaUnidadeResponse(o.unidadeId(), o.ofertadas(), o.ocupadas(),
                    o.ofertadas() == 0 ? 0 : (double) o.ocupadas() / o.ofertadas());
        }
    }

    public record OfertaGeresResponse(Long geresId, long ofertadas, long ocupadas, long vagasLivres) {

        static OfertaGeresResponse de(OfertaGeres o) {
            return new OfertaGeresResponse(o.geresId(), o.ofertadas(), o.ocupadas(), o.ofertadas() - o.ocupadas());
        }
    }

    public record PontoSerieResponse(YearMonth competencia, long ofertadas, long ocupadas, long entradas,
                                     long saidas, long filaAtual) {

        static PontoSerieResponse de(PontoSerie p) {
            return new PontoSerieResponse(p.competencia(), p.ofertadas(), p.ocupadas(), p.entradas(), p.saidas(),
                    p.filaAtual());
        }
    }

    public record DetalhamentoItemResponse(CadastroDtos.ItemAgendamentoResponse item, YearMonth inicio,
                                           YearMonth fim, IndicadoresResponse indicadores,
                                           List<DemandaGeresResponse> listaPorGeres,
                                           List<OfertaUnidadeResponse> ofertaPorUnidade,
                                           List<OfertaGeresResponse> ofertaPorGeres,
                                           List<PontoSerieResponse> serieMensal) {

        public static DetalhamentoItemResponse de(DetalhamentoItem d) {
            return new DetalhamentoItemResponse(CadastroDtos.ItemAgendamentoResponse.de(d.item()),
                    d.periodo().inicio(), d.periodo().fim(), IndicadoresResponse.de(d.indicadores()),
                    d.listaPorGeres().stream().map(g -> new DemandaGeresResponse(g.geresId(), g.filaAtual(),
                            g.mediaEntradas(), g.mediaSaidas())).toList(),
                    d.ofertaPorUnidade().stream().map(OfertaUnidadeResponse::de).toList(),
                    d.ofertaPorGeres().stream().map(OfertaGeresResponse::de).toList(),
                    d.serieMensal().stream().map(PontoSerieResponse::de).toList());
        }
    }
}
