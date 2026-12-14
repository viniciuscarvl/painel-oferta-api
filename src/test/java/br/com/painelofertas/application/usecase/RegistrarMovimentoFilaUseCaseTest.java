package br.com.painelofertas.application.usecase;

import br.com.painelofertas.application.port.ContextoUsuario;
import br.com.painelofertas.application.usecase.comum.CadastrosAtivos;
import br.com.painelofertas.application.usecase.fila.DadosMovimentoFila;
import br.com.painelofertas.application.usecase.fila.RegistrarMovimentoFilaUseCase;
import br.com.painelofertas.domain.comum.OperacaoNaoPermitidaException;
import br.com.painelofertas.domain.fila.MovimentoFila;
import br.com.painelofertas.domain.fila.MovimentoFilaRepository;
import br.com.painelofertas.domain.usuario.Perfil;
import br.com.painelofertas.domain.usuario.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.YearMonth;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class RegistrarMovimentoFilaUseCaseTest {

    private static final YearMonth ABRIL = YearMonth.of(2026, 4);

    private final MovimentoFilaRepository movimentos = mock(MovimentoFilaRepository.class);
    private final CadastrosAtivos cadastros = mock(CadastrosAtivos.class);
    private final ContextoUsuario contexto = mock(ContextoUsuario.class);

    private RegistrarMovimentoFilaUseCase useCase;

    @BeforeEach
    void preparar() {
        useCase = new RegistrarMovimentoFilaUseCase(movimentos, cadastros, contexto, new TransacaoDireta());
        when(contexto.usuarioAtual()).thenReturn(
                new Usuario(3L, "Regional IV", "r@x", "h", Perfil.GESTOR_REGIONAL, 4L, true));
        when(movimentos.salvar(any())).thenAnswer(chamada -> chamada.getArgument(0));
    }

    @Test
    void criaOMovimentoDaPropriaGeres() {
        when(movimentos.buscar(ABRIL, 10L, 4L)).thenReturn(Optional.empty());

        MovimentoFila salvo = useCase.registrar(new DadosMovimentoFila(ABRIL, 10L, 4L, 120, 30, 25));

        assertThat(salvo.getFilaAtual()).isEqualTo(120);
    }

    @Test
    void substituiOMovimentoExistenteDaCompetencia() {
        MovimentoFila existente = MovimentoFila.novo(ABRIL, 10L, 4L, 1, 1, 1);
        when(movimentos.buscar(ABRIL, 10L, 4L)).thenReturn(Optional.of(existente));

        MovimentoFila salvo = useCase.registrar(new DadosMovimentoFila(ABRIL, 10L, 4L, 80, 20, 15));

        assertThat(salvo).isSameAs(existente);
        assertThat(salvo.getEntradas()).isEqualTo(20);
    }

    @Test
    void impedeGestorRegionalDeRegistrarOutraGeres() {
        assertThatThrownBy(() -> useCase.registrar(new DadosMovimentoFila(ABRIL, 10L, 5L, 1, 1, 1)))
                .isInstanceOf(OperacaoNaoPermitidaException.class);
        verify(movimentos, never()).salvar(any());
    }
}
