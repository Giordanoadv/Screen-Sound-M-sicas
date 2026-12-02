package Desafio.Screen.Sound.Musicas.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosBuscaMusicas(@JsonAlias("recordings") List<DadosMusica> musicas) {

    public DadosBuscaMusicas {
        musicas = musicas == null ? List.of() : List.copyOf(musicas);
    }
}
