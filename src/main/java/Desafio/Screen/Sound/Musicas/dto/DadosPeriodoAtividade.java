package Desafio.Screen.Sound.Musicas.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosPeriodoAtividade(
        @JsonAlias("begin") String inicio,
        @JsonAlias("end") String fim,
        @JsonAlias("ended") Boolean encerrado) {
    // A API pode informar apenas o ano, ano-mês ou uma data completa.
}
