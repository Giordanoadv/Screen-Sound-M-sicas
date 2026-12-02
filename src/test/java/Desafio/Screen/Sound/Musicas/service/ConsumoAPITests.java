package Desafio.Screen.Sound.Musicas.service;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class ConsumoAPITests {

    private HttpServer servidor;

    @BeforeEach
    void iniciarServidorLocal() throws IOException {
        servidor = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        servidor.start();
    }

    @AfterEach
    void pararServidorLocal() {
        servidor.stop(0);
    }

    private String endereco(String caminho) {
        return "http://127.0.0.1:" + servidor.getAddress().getPort() + caminho;
    }

    @Test
    void solicitaJsonEIdentificaAAplicacao() {
        AtomicReference<String> accept = new AtomicReference<>();
        AtomicReference<String> userAgent = new AtomicReference<>();
        String corpo = "{\"artists\":[]}";

        servidor.createContext("/artist", exchange -> {
            try {
                accept.set(exchange.getRequestHeaders().getFirst("Accept"));
                userAgent.set(exchange.getRequestHeaders().getFirst("User-Agent"));
                byte[] bytes = corpo.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, bytes.length);
                exchange.getResponseBody().write(bytes);
            } finally {
                exchange.close();
            }
        });

        String resposta = new ConsumoAPI().obterDados(endereco("/artist"));

        assertEquals(corpo, resposta);
        assertEquals("application/json", accept.get());
        assertTrue(userAgent.get().startsWith("ScreenSoundMusicas/"));
        assertTrue(userAgent.get().contains("github.com/Giordanoadv/Screen-Sound-M-sicas"));
    }

    @Test
    void rejeitaErroHttpAntesDaConversaoDoCorpo() {
        servidor.createContext("/limite", exchange -> {
            exchange.sendResponseHeaders(429, -1);
            exchange.close();
        });

        IllegalStateException erro = assertThrows(IllegalStateException.class,
                () -> new ConsumoAPI().obterDados(endereco("/limite")));

        assertTrue(erro.getMessage().contains("429"));
    }

    @Test
    void preservaSinalDeInterrupcaoDaThread() {
        ConsumoAPI consumo = new ConsumoAPI();
        Thread.currentThread().interrupt();
        try {
            IllegalStateException erro = assertThrows(IllegalStateException.class,
                    () -> consumo.obterDados(endereco("/artist")));

            assertInstanceOf(InterruptedException.class, erro.getCause());
            assertTrue(Thread.currentThread().isInterrupted());
        } finally {
            Thread.interrupted();
        }
    }
}
