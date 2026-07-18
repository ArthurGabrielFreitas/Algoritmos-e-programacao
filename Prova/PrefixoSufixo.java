import java.io.IOException;
import java.util.Scanner;

public class PrefixoSufixo {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        String frase = scanner.nextLine();
        String palavra = scanner.nextLine();

        System.out.println(encontraPalavra(frase, palavra));

        scanner.close();
    }

    public static String encontraPalavra(String frase, String palavra) {
        boolean inicio = false, fim = false, ambas = false;
        // Verifica se a palavra contém a string, sendo case sensitive
        if (frase.startsWith(palavra)) {
            inicio = true;
        }
        if (frase.endsWith(palavra)) {
            fim = true;
        }
        if (inicio && fim) {
            ambas = true;
        }
        return ambas ? "Ambas" : inicio ? "Inicio" : fim ? "Fim" : "Palavra não encontrada";
    }
}
