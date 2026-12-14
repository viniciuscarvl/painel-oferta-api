package br.com.painelofertas.infrastructure.web.controller;

import br.com.painelofertas.application.usecase.painel.ConsultarDetalhamentoItemUseCase;
import br.com.painelofertas.application.usecase.painel.ConsultarPainelUseCase;
import br.com.painelofertas.application.usecase.painel.FiltroPainel;
import br.com.painelofertas.domain.comum.Periodo;
import br.com.painelofertas.domain.painel.Classificacao;
import br.com.painelofertas.domain.painel.DiagnosticoAssistencial;
import br.com.painelofertas.infrastructure.web.dto.PainelDtos.DetalhamentoItemResponse;
import br.com.painelofertas.infrastructure.web.dto.PainelDtos.PainelResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Clock;
import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/api/painel")
@RequiredArgsConstructor
public class PainelController {

    private final ConsultarPainelUseCase consultarPainel;
    private final ConsultarDetalhamentoItemUseCase consultarDetalhamento;
    private final Clock relogio;

    @GetMapping
    public PainelResponse consultar(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") YearMonth inicio,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") YearMonth fim,
            @RequestParam(required = false) Long geresId,
            @RequestParam(required = false) Classificacao classificacao,
            @RequestParam(required = false) DiagnosticoAssistencial diagnostico) {
        FiltroPainel filtro = new FiltroPainel(periodo(inicio, fim), geresId, classificacao, diagnostico);
        return PainelResponse.de(consultarPainel.executar(filtro));
    }

    @GetMapping("/competencias")
    public List<YearMonth> competencias() {
        return consultarPainel.competenciasDisponiveis();
    }

    @GetMapping("/itens/{itemId}")
    public DetalhamentoItemResponse detalhar(
            @PathVariable Long itemId,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") YearMonth inicio,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") YearMonth fim,
            @RequestParam(required = false) Long geresId) {
        return DetalhamentoItemResponse.de(consultarDetalhamento.executar(itemId, periodo(inicio, fim), geresId));
    }

    /** Sem datas, usa a competência mais recente com dados (UC09, passo 1). */
    private Periodo periodo(YearMonth inicio, YearMonth fim) {
        YearMonth padrao = consultarPainel.competenciasDisponiveis().stream()
                .findFirst()
                .orElse(YearMonth.now(relogio));
        YearMonth fimEfetivo = fim != null ? fim : (inicio != null ? inicio : padrao);
        YearMonth inicioEfetivo = inicio != null ? inicio : fimEfetivo;
        return Periodo.de(inicioEfetivo, fimEfetivo);
    }
}
