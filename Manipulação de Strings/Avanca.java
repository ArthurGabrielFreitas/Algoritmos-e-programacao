import java.io.IOException;
import java.util.Scanner;

public class Avanca {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        // Consome a quebra de linha após o número
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            String palavras = scanner.nextLine();

            System.out.println(avancaLetras(palavras));
        }

        scanner.close();
    }

    public static int avancaLetras(String palavra) {
        String[] partes = palavra.split(" ");
        int quantidade = 0, diferenca;

        for (int i = 0; i < partes[0].length(); i++) {
            // Pega a diferença do segundo caractere menos o primeiro
            diferenca = partes[1].charAt(i) - partes[0].charAt(i);
            // Se a diferença for negativa, significa que passou de 'z' e deve voltar ao
            // início do alfabeto
            quantidade += diferenca >= 0 ? diferenca : 26 + diferenca;
        }

        return quantidade;
    }
}
