package Categorias;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)

public record Artista(@JsonAlias("artist") String nome,
                      @JsonAlias("Type")  String tipo,
                      @JsonAlias("genre") String genero,
                      @JsonAlias("area") String local,
                      @JsonAlias("Begin") Integer anoComeco,
                      @JsonAlias("place,") String localDoComeco,
                      @JsonAlias("End") Integer anoFim,
                      @JsonAlias("End area") String localDoFim


) {
}
