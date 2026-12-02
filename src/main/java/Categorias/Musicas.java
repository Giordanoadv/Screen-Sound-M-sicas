package Categorias;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)

public record Musicas(@JsonAlias("titulo") String titulo,
                      @JsonAlias("descricao") String descricao

) {
}
