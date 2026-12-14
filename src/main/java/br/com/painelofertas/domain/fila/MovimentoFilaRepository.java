package br.com.painelofertas.domain.fila;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

public interface MovimentoFilaRepository {

    MovimentoFila salvar(MovimentoFila movimento);

    Optional<MovimentoFila> buscar(YearMonth competencia, Long itemId, Long geresId);

    List<MovimentoFila> listar(YearMonth competencia, Long geresId, Long itemId);
}
