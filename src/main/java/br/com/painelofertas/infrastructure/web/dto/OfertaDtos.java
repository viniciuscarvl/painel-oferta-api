package br.com.painelofertas.infrastructure.web.dto;

import br.com.painelofertas.application.usecase.fila.DadosMovimentoFila;
import br.com.painelofertas.application.usecase.oferta.DadosRemanejamento;
import br.com.painelofertas.application.usecase.oferta.NovaOferta;
import br.com.painelofertas.application.usecase.oferta.ProducaoCota;
import br.com.painelofertas.domain.fila.MovimentoFila;
import br.com.painelofertas.domain.oferta.CotaGeres;
import br.com.painelofertas.domain.oferta.OfertaVagas;
import br.com.painelofertas.domain.oferta.Remanejamento;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

public final class OfertaDtos {

    private OfertaDtos() {
    }

    public record CotaRequest(@NotNull Long geresId, @NotNull @Positive Integer vagas) {
    }

    public record NovaOfertaRequest(@NotNull YearMonth competencia, @NotNull Long itemId, @NotNull Long unidadeId,
                                    @NotEmpty @Valid List<CotaRequest> cotas) {

        public NovaOferta paraDados() {
            return new NovaOferta(competencia, itemId, unidadeId,
                    cotas.stream().map(cota -> new NovaOferta.NovaCota(cota.geresId(), cota.vagas())).toList());
        }
    }

    public record CotaResponse(Long id, Long geresId, int vagasOfertadas, int vagasOcupadas,
                               int atendimentosRealizados, int faltas, int vagasLivres) {

        static CotaResponse de(CotaGeres cota) {
            return new CotaResponse(cota.getId(), cota.getGeresId(), cota.getVagasOfertadas(),
                    cota.getVagasOcupadas(), cota.getAtendimentosRealizados(), cota.getFaltas(), cota.vagasLivres());
        }
    }

    public record OfertaResponse(Long id, YearMonth competencia, Long itemId, Long unidadeId, int totalOfertado,
                                 int totalOcupado, List<CotaResponse> cotas) {

        public static OfertaResponse de(OfertaVagas oferta) {
            return new OfertaResponse(oferta.getId(), oferta.getCompetencia(), oferta.getItemId(),
                    oferta.getUnidadeId(), oferta.totalOfertado(), oferta.totalOcupado(),
                    oferta.getCotas().stream().map(CotaResponse::de).toList());
        }
    }

    public record ProducaoCotaRequest(@NotNull Long geresId, @NotNull @PositiveOrZero Integer ocupadas,
                                      @NotNull @PositiveOrZero Integer realizados,
                                      @NotNull @PositiveOrZero Integer faltas) {
    }

    public record ProducaoRequest(@NotEmpty @Valid List<ProducaoCotaRequest> cotas) {

        public List<ProducaoCota> paraDados() {
            return cotas.stream()
                    .map(c -> new ProducaoCota(c.geresId(), c.ocupadas(), c.realizados(), c.faltas()))
                    .toList();
        }
    }

    public record RemanejamentoRequest(@NotNull Long geresOrigemId, @NotNull Long geresDestinoId,
                                       @NotNull @Positive Integer quantidade,
                                       @NotBlank @Size(max = 500) String justificativa) {

        public DadosRemanejamento paraDados() {
            return new DadosRemanejamento(geresOrigemId, geresDestinoId, quantidade, justificativa);
        }
    }

    public record RemanejamentoResponse(Long id, Long ofertaId, Long geresOrigemId, Long geresDestinoId,
                                        int quantidade, String justificativa, Long usuarioId, String usuarioNome,
                                        LocalDateTime dataHora) {

        public static RemanejamentoResponse de(Remanejamento r) {
            return new RemanejamentoResponse(r.id(), r.ofertaId(), r.geresOrigemId(), r.geresDestinoId(),
                    r.quantidade(), r.justificativa(), r.usuarioId(), r.usuarioNome(), r.dataHora());
        }
    }

    public record MovimentoFilaRequest(@NotNull YearMonth competencia, @NotNull Long itemId, @NotNull Long geresId,
                                       @NotNull @PositiveOrZero Integer filaAtual,
                                       @NotNull @PositiveOrZero Integer entradas,
                                       @NotNull @PositiveOrZero Integer saidas) {

        public DadosMovimentoFila paraDados() {
            return new DadosMovimentoFila(competencia, itemId, geresId, filaAtual, entradas, saidas);
        }
    }

    public record MovimentoFilaResponse(Long id, YearMonth competencia, Long itemId, Long geresId, int filaAtual,
                                        int entradas, int saidas) {

        public static MovimentoFilaResponse de(MovimentoFila m) {
            return new MovimentoFilaResponse(m.getId(), m.getCompetencia(), m.getItemId(), m.getGeresId(),
                    m.getFilaAtual(), m.getEntradas(), m.getSaidas());
        }
    }
}
