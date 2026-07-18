import java.io.IOException;
import java.util.Scanner;

public class OBI {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        // Consome a quebra de linha após o número
        scanner.nextLine();
        String linha = scanner.nextLine();

        System.out.println(consertaPalavras(linha));

        scanner.close();
    }

    public static String consertaPalavras(String linha) {

        return linha.replaceAll("\\bOB[a-zA-Z]\\b", "OBI").replaceAll("\\bUR[a-zA-Z]\\b", "URI");
    }
}
