package br.com.painelofertas.domain.oferta;

import java.time.YearMonth;
import java.util.List;

public interface RemanejamentoRepository {

    Remanejamento salvar(Remanejamento remanejamento);

    List<Remanejamento> listar(YearMonth competencia, Long ofertaId);
}
