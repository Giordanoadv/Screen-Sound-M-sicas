package Desafio.Screen.Sound.Musicas.service;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);
}
