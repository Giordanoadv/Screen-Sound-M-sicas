package Desafio.Screen.Sound.Musicas.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class ConsumoAPI {

    private static final String USER_AGENT =
            "ScreenSoundMusicas/1.0 (https://github.com/Giordanoadv/Screen-Sound-M-sicas)";
    private static final long INTERVALO_MUSICBRAINZ = TimeUnit.SECONDS.toNanos(1);
    private static long ultimaConsultaMusicBrainz;

    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public String obterDados(String endereco) {
        URI uri = URI.create(endereco);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .timeout(Duration.ofSeconds(30))
                .header("Accept", "application/json")
                .header("User-Agent", USER_AGENT)
                .GET()
                .build();

        try {
            aguardarIntervaloMusicBrainz(uri);
            HttpResponse<String> response = client.send(
                    request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                throw new IllegalStateException(
                        "A consulta à API falhou. Código HTTP: " + response.statusCode());
            }
            return response.body();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("A consulta à API foi interrompida.", e);
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível acessar a API.", e);
        }
    }

    // A MusicBrainz permite no máximo uma requisição por segundo por aplicação.
    private static synchronized void aguardarIntervaloMusicBrainz(URI uri)
            throws InterruptedException {
        if (!"musicbrainz.org".equalsIgnoreCase(uri.getHost())) {
            return;
        }
        if (ultimaConsultaMusicBrainz != 0) {
            long restante = INTERVALO_MUSICBRAINZ
                    - (System.nanoTime() - ultimaConsultaMusicBrainz);
            if (restante > 0) {
                TimeUnit.NANOSECONDS.sleep(restante);
            }
        }
        ultimaConsultaMusicBrainz = System.nanoTime();
    }
}
