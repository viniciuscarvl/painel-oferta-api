package br.com.painelofertas.domain.oferta;

import br.com.painelofertas.domain.comum.RegraNegocioException;
import br.com.painelofertas.domain.comum.Validacao;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Vagas de um item em uma unidade executante e competência, distribuídas em cotas por Geres. */
public class OfertaVagas {

    private final Long id;
    private final YearMonth competencia;
    private final Long itemId;
    private final Long unidadeId;
    private final List<CotaGeres> cotas;

    public OfertaVagas(Long id, YearMonth competencia, Long itemId, Long unidadeId, List<CotaGeres> cotas) {
        this.id = id;
        this.competencia = competencia;
        this.itemId = itemId;
        this.unidadeId = unidadeId;
        this.cotas = new ArrayList<>(cotas);
    }

    public static OfertaVagas nova(YearMonth competencia, Long itemId, Long unidadeId) {
        Validacao.obrigatorio(competencia, "Competência");
        Validacao.obrigatorio(itemId, "Item de agendamento");
        Validacao.obrigatorio(unidadeId, "Unidade executante");
        return new OfertaVagas(null, competencia, itemId, unidadeId, List.of());
    }

    public void adicionarCota(Long geresId, int vagas) {
        if (cotaDa(geresId).isPresent()) {
            throw new RegraNegocioException("Cada Geres pode ter apenas uma cota na oferta.");
        }
        cotas.add(CotaGeres.nova(geresId, vagas));
    }

    public void validarCotas() {
        Validacao.verdadeiro(!cotas.isEmpty(), "A oferta deve ter ao menos uma cota.");
    }

    public void registrarProducao(Long geresId, int ocupadas, int realizados, int faltas) {
        cotaObrigatoria(geresId).registrarProducao(ocupadas, realizados, faltas);
    }

    public void remanejar(Long geresOrigemId, Long geresDestinoId, int quantidade) {
        Validacao.obrigatorio(geresOrigemId, "Geres de origem");
        Validacao.obrigatorio(geresDestinoId, "Geres de destino");
        Validacao.verdadeiro(!Objects.equals(geresOrigemId, geresDestinoId),
                "A Geres de origem e a de destino devem ser diferentes.");
        CotaGeres origem = cotaObrigatoria(geresOrigemId);
        origem.reduzir(quantidade);
        cotaDa(geresDestinoId).ifPresentOrElse(
                destino -> destino.acrescentar(quantidade),
                () -> cotas.add(CotaGeres.nova(geresDestinoId, quantidade)));
    }

    public int totalOfertado() {
        return cotas.stream().mapToInt(CotaGeres::getVagasOfertadas).sum();
    }

    public int totalOcupado() {
        return cotas.stream().mapToInt(CotaGeres::getVagasOcupadas).sum();
    }

    public boolean possuiOcupacao() {
        return totalOcupado() > 0;
    }

    public Optional<CotaGeres> cotaDa(Long geresId) {
        return cotas.stream().filter(cota -> Objects.equals(cota.getGeresId(), geresId)).findFirst();
    }

    private CotaGeres cotaObrigatoria(Long geresId) {
        return cotaDa(geresId).orElseThrow(
                () -> new RegraNegocioException("A oferta não tem cota para a Geres informada."));
    }

    public Long getId() { return id; }
    public YearMonth getCompetencia() { return competencia; }
    public Long getItemId() { return itemId; }
    public Long getUnidadeId() { return unidadeId; }
    public List<CotaGeres> getCotas() { return Collections.unmodifiableList(cotas); }
}
