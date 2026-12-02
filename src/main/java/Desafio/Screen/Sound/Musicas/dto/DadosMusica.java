package Desafio.Screen.Sound.Musicas.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// Representa uma gravação (recording) da MusicBrainz.
@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosMusica(
        String id,
        @JsonAlias("title") String titulo,
        @JsonAlias("disambiguation") String descricao) {
}
