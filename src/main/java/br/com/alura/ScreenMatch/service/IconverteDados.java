package br.com.alura.ScreenMatch.service;

public interface IconverteDados {
    <T> T obterDados(String json, Class<T> classe);
}
