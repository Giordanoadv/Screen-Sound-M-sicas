package Principal;

import Services.ConsumoAPI;
import Services.ConverteDados;

import java.util.Scanner;

public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private ConsumoAPI consumo = new ConsumoAPI();
    private ConverteDados conversor = new ConverteDados();
    private final String ENDERECO = "https://musicbrainz.org/ws/2/";
    private final String API_KEY = "MyAwesomeTagger/1.2.0 ( giordanoadv@hotmail.com )";
}
