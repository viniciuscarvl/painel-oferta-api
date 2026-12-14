package br.com.painelofertas.application.usecase;

import br.com.painelofertas.application.port.ContextoUsuario;
import br.com.painelofertas.application.usecase.comum.CadastrosAtivos;
import br.com.painelofertas.application.usecase.oferta.DadosRemanejamento;
import br.com.painelofertas.application.usecase.oferta.RemanejarCotaUseCase;
import br.com.painelofertas.domain.comum.RecursoNaoEncontradoException;
import br.com.painelofertas.domain.comum.RegraNegocioException;
import br.com.painelofertas.domain.oferta.OfertaVagas;
import br.com.painelofertas.domain.oferta.OfertaVagasRepository;
import br.com.painelofertas.domain.oferta.Remanejamento;
import br.com.painelofertas.domain.oferta.RemanejamentoRepository;
import br.com.painelofertas.domain.usuario.Perfil;
import br.com.painelofertas.domain.usuario.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.ZoneOffset;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class RemanejarCotaUseCaseTest {

    private final OfertaVagasRepository ofertas = mock(OfertaVagasRepository.class);
    private final RemanejamentoRepository remanejamentos = mock(RemanejamentoRepository.class);
    private final CadastrosAtivos cadastros = mock(CadastrosAtivos.class);
    private final ContextoUsuario contexto = mock(ContextoUsuario.class);
    private final Clock relogio = Clock.fixed(Instant.parse("2026-04-10T12:00:00Z"), ZoneOffset.UTC);

    private RemanejarCotaUseCase useCase;
    private OfertaVagas oferta;

    @BeforeEach
    void preparar() {
        useCase = new RemanejarCotaUseCase(ofertas, remanejamentos, cadastros, contexto, new TransacaoDireta(),
                relogio);
        oferta = OfertaVagas.nova(YearMonth.of(2026, 4), 1L, 1L);
        oferta.adicionarCota(1L, 30);
        oferta.adicionarCota(4L, 10);
        when(contexto.usuarioAtual()).thenReturn(
                new Usuario(7L, "Gestora Central", "gc@x", "h", Perfil.GESTOR_CENTRAL, null, true));
        when(ofertas.buscarPorId(99L)).thenReturn(Optional.of(oferta));
        when(remanejamentos.salvar(any())).thenAnswer(chamada -> chamada.getArgument(0));
    }

    @Test
    void moveAsVagasERegistraQuemFezEQuando() {
        Remanejamento resultado = useCase.executar(99L, new DadosRemanejamento(1L, 4L, 5, "Fila maior no Agreste"));

        assertThat(oferta.cotaDa(1L).orElseThrow().getVagasOfertadas()).isEqualTo(25);
        assertThat(oferta.cotaDa(4L).orElseThrow().getVagasOfertadas()).isEqualTo(15);
        assertThat(resultado.usuarioId()).isEqualTo(7L);
        assertThat(resultado.dataHora()).isEqualTo(LocalDateTime.of(2026, 4, 10, 12, 0));
        verify(ofertas).salvar(oferta);
    }

    @Test
    void exigeJustificativa() {
        assertThatThrownBy(() -> useCase.executar(99L, new DadosRemanejamento(1L, 4L, 5, "  ")))
                .isInstanceOf(RegraNegocioException.class);
        verify(ofertas, never()).salvar(any());
    }

    @Test
    void falhaQuandoAOfertaNaoExiste() {
        assertThatThrownBy(() -> useCase.executar(1L, new DadosRemanejamento(1L, 4L, 5, "x")))
                .isInstanceOf(RecursoNaoEncontradoException.class);
    }
}
