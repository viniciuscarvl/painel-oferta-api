package br.com.painelofertas.infrastructure.persistence.mapper;

import br.com.painelofertas.domain.geres.Geres;
import br.com.painelofertas.domain.item.ItemAgendamento;
import br.com.painelofertas.domain.unidade.UnidadeExecutante;
import br.com.painelofertas.domain.usuario.Usuario;
import br.com.painelofertas.infrastructure.persistence.entity.GeresEntity;
import br.com.painelofertas.infrastructure.persistence.entity.ItemAgendamentoEntity;
import br.com.painelofertas.infrastructure.persistence.entity.UnidadeExecutanteEntity;
import br.com.painelofertas.infrastructure.persistence.entity.UsuarioEntity;

/** Conversões entre entidades de domínio e entidades JPA dos cadastros. */
public final class CadastroMapper {

    private CadastroMapper() {
    }

    public static ItemAgendamento paraDominio(ItemAgendamentoEntity entidade) {
        return new ItemAgendamento(entidade.getId(), entidade.getCodigo(), entidade.getNome(), entidade.getTipo(),
                entidade.isAtivo());
    }

    public static ItemAgendamentoEntity paraEntidade(ItemAgendamento item) {
        return new ItemAgendamentoEntity(item.getId(), item.getCodigo(), item.getNome(), item.getTipo(),
                item.isAtivo());
    }

    public static Geres paraDominio(GeresEntity entidade) {
        return new Geres(entidade.getId(), entidade.getNumero(), entidade.getNome(), entidade.getMunicipioSede(),
                entidade.isAtivo());
    }

    public static GeresEntity paraEntidade(Geres geres) {
        return new GeresEntity(geres.getId(), geres.getNumero(), geres.getNome(), geres.getMunicipioSede(),
                geres.isAtivo());
    }

    public static UnidadeExecutante paraDominio(UnidadeExecutanteEntity entidade) {
        return new UnidadeExecutante(entidade.getId(), entidade.getCnes(), entidade.getNome(),
                entidade.getMunicipio(), entidade.getNivel(), entidade.getGeresId(), entidade.isAtivo());
    }

    public static UnidadeExecutanteEntity paraEntidade(UnidadeExecutante unidade) {
        return new UnidadeExecutanteEntity(unidade.getId(), unidade.getCnes(), unidade.getNome(),
                unidade.getMunicipio(), unidade.getNivel(), unidade.getGeresId(), unidade.isAtivo());
    }

    public static Usuario paraDominio(UsuarioEntity entidade) {
        return new Usuario(entidade.getId(), entidade.getNome(), entidade.getEmail(), entidade.getSenhaHash(),
                entidade.getPerfil(), entidade.getGeresId(), entidade.isAtivo());
    }
}
