package br.com.painelofertas.application.usecase.unidade;

import br.com.painelofertas.domain.comum.RecursoNaoEncontradoException;
import br.com.painelofertas.domain.comum.RegraNegocioException;
import br.com.painelofertas.domain.geres.Geres;
import br.com.painelofertas.domain.geres.GeresRepository;
import br.com.painelofertas.domain.unidade.UnidadeExecutante;
import br.com.painelofertas.domain.unidade.UnidadeExecutanteRepository;

import java.util.List;

/** UC04 — Manter unidades executantes. */
public class ManterUnidadeExecutanteUseCase {

    private final UnidadeExecutanteRepository unidades;
    private final GeresRepository geresRepository;

    public ManterUnidadeExecutanteUseCase(UnidadeExecutanteRepository unidades, GeresRepository geresRepository) {
        this.unidades = unidades;
        this.geresRepository = geresRepository;
    }

    public List<UnidadeExecutante> listar(String busca, Boolean ativo, Long geresId) {
        return unidades.listar(busca, ativo, geresId);
    }

    public UnidadeExecutante buscar(Long id) {
        return unidades.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Unidade executante não encontrada."));
    }

    public UnidadeExecutante cadastrar(DadosUnidadeExecutante dados) {
        UnidadeExecutante unidade = UnidadeExecutante.nova(dados.cnes(), dados.nome(), dados.municipio(),
                dados.nivel(), dados.geresId());
        validar(unidade, null);
        return unidades.salvar(unidade);
    }

    public UnidadeExecutante atualizar(Long id, DadosUnidadeExecutante dados) {
        UnidadeExecutante unidade = buscar(id);
        unidade.atualizar(dados.cnes(), dados.nome(), dados.municipio(), dados.nivel(), dados.geresId());
        validar(unidade, id);
        return unidades.salvar(unidade);
    }

    public UnidadeExecutante inativar(Long id) {
        UnidadeExecutante unidade = buscar(id);
        unidade.inativar();
        return unidades.salvar(unidade);
    }

    public UnidadeExecutante ativar(Long id) {
        UnidadeExecutante unidade = buscar(id);
        unidade.ativar();
        return unidades.salvar(unidade);
    }

    private void validar(UnidadeExecutante unidade, Long ignorarId) {
        boolean geresAtiva = geresRepository.buscarPorId(unidade.getGeresId()).map(Geres::isAtivo).orElse(false);
        if (!geresAtiva) {
            throw new RegraNegocioException("A Geres de localização deve existir e estar ativa.");
        }
        if (unidades.existeCnes(unidade.getCnes(), ignorarId)) {
            throw new RegraNegocioException("Já existe unidade executante com o CNES " + unidade.getCnes() + ".");
        }
    }
}
