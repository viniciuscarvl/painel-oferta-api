package br.com.painelofertas.domain.geres;

import java.util.List;
import java.util.Optional;

public interface GeresRepository {

    Geres salvar(Geres geres);

    Optional<Geres> buscarPorId(Long id);

    boolean existeNumero(int numero, Long ignorarId);

    List<Geres> listar(String busca, Boolean ativo);
}
