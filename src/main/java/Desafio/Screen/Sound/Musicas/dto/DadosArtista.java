package Desafio.Screen.Sound.Musicas.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosArtista(
        String id,
        @JsonAlias("name") String nome,
        @JsonAlias("type") String tipo,
        @JsonAlias("genres") List<DadosGenero> generos,
        @JsonAlias("area") DadosArea local,
        @JsonAlias("life-span") DadosPeriodoAtividade periodoAtividade,
        @JsonAlias("begin-area") DadosArea localDoComeco,
        @JsonAlias("end-area") DadosArea localDoFim) {

    public DadosArtista {
        generos = generos == null ? List.of() : List.copyOf(generos);
    }
}
