package br.com.painelofertas.application.port;

public interface CodificadorSenha {

    boolean confere(String senhaInformada, String senhaHash);
}
