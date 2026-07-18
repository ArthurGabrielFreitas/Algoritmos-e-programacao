import java.io.IOException;
import java.util.Scanner;

public class Joulupukki {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        // Consome a quebra de linha após o número
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            String palavras = scanner.nextLine();

            System.out.println(consertaJolupukki(palavras));
        }

        scanner.close();
    }

    public static String consertaJolupukki(String linha) {        
        return linha.replaceAll("[A-z]oulupukk[a-zA-z]", "Joulupukki");
    }
}
