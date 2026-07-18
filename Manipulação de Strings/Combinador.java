import java.io.IOException;
import java.util.Scanner;

public class Combinador {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        // Consome a quebra de linha após o número
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            String palavras = scanner.nextLine();

            System.out.println(combinaPalavras(palavras));
        }

        scanner.close();
    }

    public static String combinaPalavras(String palavra) {
        String palavraNova = "";
        String[] partes = palavra.split("\s");

        // Declara o índice fora do for para poder usá-lo depois
        int i = 0;
        for (; i < partes[0].length() && i < partes[1].length(); i++) {
            palavraNova += partes[0].charAt(i);
            palavraNova += partes[1].charAt(i);
        }

        // Adiciona o restante da palavra que sobrou, sem ter que verificar qual sobrou
        palavraNova += partes[0].substring(i);
        palavraNova += partes[1].substring(i);

        return palavraNova;
    }
}
