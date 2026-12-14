package br.com.painelofertas.domain.unidade;

import java.util.List;
import java.util.Optional;

public interface UnidadeExecutanteRepository {

    UnidadeExecutante salvar(UnidadeExecutante unidade);

    Optional<UnidadeExecutante> buscarPorId(Long id);

    boolean existeCnes(String cnes, Long ignorarId);

    List<UnidadeExecutante> listar(String busca, Boolean ativo, Long geresId);
}
