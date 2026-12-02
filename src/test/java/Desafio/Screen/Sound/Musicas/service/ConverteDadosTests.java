package Desafio.Screen.Sound.Musicas.service;

import Desafio.Screen.Sound.Musicas.dto.DadosArtista;
import Desafio.Screen.Sound.Musicas.dto.DadosBuscaArtistas;
import Desafio.Screen.Sound.Musicas.dto.DadosBuscaMusicas;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConverteDadosTests {

    private final ConverteDados conversor = new ConverteDados();

    @Test
    void converteBuscaComObjetosAninhadosEDatasParciais() {
        String json = """
                {
                  "count": 1,
                  "offset": 0,
                  "artists": [{
                    "id": "artista-mbid",
                    "name": "Kiss",
                    "type": "Group",
                    "genres": [{"name": "hard rock", "count": 10}],
                    "area": {"id": "pais-mbid", "name": "United States"},
                    "begin-area": {"id": "cidade-mbid", "name": "New York"},
                    "end-area": null,
                    "life-span": {"begin": "1973", "end": null, "ended": false},
                    "campo-desconhecido": "ignorado"
                  }]
                }
                """;

        DadosBuscaArtistas dados = conversor.obterDados(json, DadosBuscaArtistas.class);
        DadosArtista artista = dados.artistas().get(0);

        assertEquals(1, dados.artistas().size());
        assertEquals("Kiss", artista.nome());
        assertEquals("Group", artista.tipo());
        assertEquals("United States", artista.local().nome());
        assertEquals("New York", artista.localDoComeco().nome());
        assertEquals("1973", artista.periodoAtividade().inicio());
        assertNull(artista.periodoAtividade().fim());
        assertEquals("hard rock", artista.generos().get(0).nome());
    }

    @Test
    void converteBuscaDeGravacoes() {
        String json = """
                {
                  "count": 1,
                  "recordings": [{
                    "id": "gravacao-mbid",
                    "title": "Love Gun",
                    "disambiguation": "studio version",
                    "length": 196000
                  }]
                }
                """;

        DadosBuscaMusicas dados = conversor.obterDados(json, DadosBuscaMusicas.class);

        assertEquals(1, dados.musicas().size());
        assertEquals("Love Gun", dados.musicas().get(0).titulo());
        assertEquals("studio version", dados.musicas().get(0).descricao());
    }

    @Test
    void aceitaArtistaSemCamposOpcionais() {
        DadosArtista artista = conversor.obterDados(
                "{\"id\":\"mbid\",\"name\":\"Artista sem detalhes\"}", DadosArtista.class);

        assertTrue(artista.generos().isEmpty());
        assertNull(artista.local());
        assertNull(artista.periodoAtividade());
    }

    @Test
    void informaOProblemaQuandoOJsonEInvalido() {
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> conversor.obterDados("isto não é JSON", DadosArtista.class));

        assertTrue(erro.getMessage().contains("DadosArtista"));
        assertNotNull(erro.getCause());
    }
}
