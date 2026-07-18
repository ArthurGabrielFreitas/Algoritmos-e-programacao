import java.io.IOException;
import java.util.Scanner;

public class Encaixa {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        // Consome a quebra de linha após o número
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            String palavras = scanner.nextLine();

            System.out.println(encaixa(palavras));
        }

        scanner.close();
    }

    public static String encaixa(String palavras) {
        String[] partes = palavras.split("\s");
        // Ternário para verificar se a primeira string termina com a segunda
        return partes[0].endsWith(partes[1]) ? "encaixa" : "nao encaixa";
    }
}
