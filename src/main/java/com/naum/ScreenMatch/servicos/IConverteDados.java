package com.naum.ScreenMatch.servicos;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);
}
