package Desafio.Screen.Sound.Musicas.model;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class RelacionamentoArtistaMusicaTests {

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void persisteArtistaComMusicasERelacionamento() {
        Artista artista = new Artista("Kiss", TipoArtista.BANDA);
        artista.adicionarMusica(new Musica("Love Gun"));
        artista.adicionarMusica(new Musica("Detroit Rock City"));

        entityManager.persist(artista);
        entityManager.flush();
        Long artistaId = artista.getId();
        entityManager.clear();

        Artista salvo = entityManager.find(Artista.class, artistaId);
        assertEquals(2, salvo.getMusicas().size());
        for (Musica musica : salvo.getMusicas()) {
            assertNotNull(musica.getId());
            assertEquals(artistaId, musica.getArtista().getId());
        }

        Object tipoSalvo = entityManager.createNativeQuery(
                        "select tipo from artistas where id = :id")
                .setParameter("id", artistaId)
                .getSingleResult();
        assertEquals("BANDA", tipoSalvo);
    }

    @Test
    void impedeQueAMesmaMusicaFiqueNasListasDeDoisArtistas() {
        Artista primeiro = new Artista("Kiss", TipoArtista.BANDA);
        Artista segundo = new Artista("Outro artista", TipoArtista.SOLO);
        Musica musica = new Musica("Love Gun");
        primeiro.adicionarMusica(musica);

        assertThrows(IllegalArgumentException.class, () -> segundo.adicionarMusica(musica));
        assertSame(primeiro, musica.getArtista());
        assertEquals(1, primeiro.getMusicas().size());
        assertTrue(segundo.getMusicas().isEmpty());
    }
}
