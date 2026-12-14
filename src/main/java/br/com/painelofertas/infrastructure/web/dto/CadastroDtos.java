package br.com.painelofertas.infrastructure.web.dto;

import br.com.painelofertas.application.usecase.geres.DadosGeres;
import br.com.painelofertas.application.usecase.item.DadosItemAgendamento;
import br.com.painelofertas.application.usecase.unidade.DadosUnidadeExecutante;
import br.com.painelofertas.domain.geres.Geres;
import br.com.painelofertas.domain.item.ItemAgendamento;
import br.com.painelofertas.domain.item.TipoItem;
import br.com.painelofertas.domain.unidade.NivelUnidade;
import br.com.painelofertas.domain.unidade.UnidadeExecutante;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public final class CadastroDtos {

    private CadastroDtos() {
    }

    public record ItemAgendamentoRequest(@NotBlank @Size(max = 20) String codigo,
                                         @NotBlank @Size(max = 150) String nome,
                                         @NotNull TipoItem tipo) {

        public DadosItemAgendamento paraDados() {
            return new DadosItemAgendamento(codigo, nome, tipo);
        }
    }

    public record ItemAgendamentoResponse(Long id, String codigo, String nome, TipoItem tipo, boolean ativo) {

        public static ItemAgendamentoResponse de(ItemAgendamento item) {
            return new ItemAgendamentoResponse(item.getId(), item.getCodigo(), item.getNome(), item.getTipo(),
                    item.isAtivo());
        }
    }

    public record GeresRequest(@NotNull @Min(1) @Max(99) Integer numero,
                               @NotBlank @Size(max = 100) String nome,
                               @NotBlank @Size(max = 100) String municipioSede) {

        public DadosGeres paraDados() {
            return new DadosGeres(numero, nome, municipioSede);
        }
    }

    public record GeresResponse(Long id, int numero, String nome, String municipioSede, boolean ativo) {

        public static GeresResponse de(Geres geres) {
            return new GeresResponse(geres.getId(), geres.getNumero(), geres.getNome(), geres.getMunicipioSede(),
                    geres.isAtivo());
        }
    }

    public record UnidadeExecutanteRequest(@NotBlank @Pattern(regexp = "\\d{7}",
                                                   message = "deve ter exatamente 7 dígitos") String cnes,
                                           @NotBlank @Size(max = 150) String nome,
                                           @NotBlank @Size(max = 100) String municipio,
                                           @NotNull NivelUnidade nivel,
                                           @NotNull Long geresId) {

        public DadosUnidadeExecutante paraDados() {
            return new DadosUnidadeExecutante(cnes, nome, municipio, nivel, geresId);
        }
    }

    public record UnidadeExecutanteResponse(Long id, String cnes, String nome, String municipio, NivelUnidade nivel,
                                            Long geresId, boolean ativo) {

        public static UnidadeExecutanteResponse de(UnidadeExecutante unidade) {
            return new UnidadeExecutanteResponse(unidade.getId(), unidade.getCnes(), unidade.getNome(),
                    unidade.getMunicipio(), unidade.getNivel(), unidade.getGeresId(), unidade.isAtivo());
        }
    }
}
