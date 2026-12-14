package br.com.painelofertas.domain.oferta;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

public interface OfertaVagasRepository {

    OfertaVagas salvar(OfertaVagas oferta);

    Optional<OfertaVagas> buscarPorId(Long id);

    boolean existe(YearMonth competencia, Long itemId, Long unidadeId);

    List<OfertaVagas> listar(YearMonth competencia, Long itemId, Long unidadeId);

    void excluir(Long id);
}
