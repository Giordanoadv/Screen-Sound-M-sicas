package Desafio.Screen.Sound.Musicas.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosGenero(@JsonAlias("name") String nome) {
}
