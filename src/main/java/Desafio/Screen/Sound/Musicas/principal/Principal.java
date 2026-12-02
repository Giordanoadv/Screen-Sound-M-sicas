package Desafio.Screen.Sound.Musicas.principal;

import Desafio.Screen.Sound.Musicas.service.ConsumoAPI;
import Desafio.Screen.Sound.Musicas.service.ConverteDados;

import java.util.Scanner;

public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private ConsumoAPI consumo = new ConsumoAPI();
    private ConverteDados conversor = new ConverteDados();
    private final String ENDERECO = "https://musicbrainz.org/ws/2/";
}
