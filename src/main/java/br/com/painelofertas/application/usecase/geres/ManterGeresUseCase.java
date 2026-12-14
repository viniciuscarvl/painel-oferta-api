package br.com.painelofertas.application.usecase.geres;

import br.com.painelofertas.domain.comum.RecursoNaoEncontradoException;
import br.com.painelofertas.domain.comum.RegraNegocioException;
import br.com.painelofertas.domain.geres.Geres;
import br.com.painelofertas.domain.geres.GeresRepository;

import java.util.List;

/** UC03 — Manter Geres. */
public class ManterGeresUseCase {

    private final GeresRepository geresRepository;

    public ManterGeresUseCase(GeresRepository geresRepository) {
        this.geresRepository = geresRepository;
    }

    public List<Geres> listar(String busca, Boolean ativo) {
        return geresRepository.listar(busca, ativo);
    }

    public Geres buscar(Long id) {
        return geresRepository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Geres não encontrada."));
    }

    public Geres cadastrar(DadosGeres dados) {
        Geres geres = Geres.nova(dados.numero(), dados.nome(), dados.municipioSede());
        garantirNumeroUnico(geres.getNumero(), null);
        return geresRepository.salvar(geres);
    }

    public Geres atualizar(Long id, DadosGeres dados) {
        Geres geres = buscar(id);
        geres.atualizar(dados.numero(), dados.nome(), dados.municipioSede());
        garantirNumeroUnico(geres.getNumero(), id);
        return geresRepository.salvar(geres);
    }

    public Geres inativar(Long id) {
        Geres geres = buscar(id);
        geres.inativar();
        return geresRepository.salvar(geres);
    }

    public Geres ativar(Long id) {
        Geres geres = buscar(id);
        geres.ativar();
        return geresRepository.salvar(geres);
    }

    private void garantirNumeroUnico(int numero, Long ignorarId) {
        if (geresRepository.existeNumero(numero, ignorarId)) {
            throw new RegraNegocioException("Já existe Geres com o número " + numero + ".");
        }
    }
}
