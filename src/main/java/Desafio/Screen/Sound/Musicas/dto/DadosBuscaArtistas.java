package Desafio.Screen.Sound.Musicas.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

// A busca retorna um objeto contendo "artists", e não um artista isolado.
@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosBuscaArtistas(@JsonAlias("artists") List<DadosArtista> artistas) {

    public DadosBuscaArtistas {
        artistas = artistas == null ? List.of() : List.copyOf(artistas);
    }
}
