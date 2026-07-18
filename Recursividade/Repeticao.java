import java.io.IOException;
import java.util.Scanner;

public class Repeticao {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        int n = scanner.nextInt();

        // Imprime o retorno do método repeticao
        System.out.println(repeticao(t, n));

        scanner.close();
    }

    public static String repeticao(int t, int n) {
        if (n > 1) {
            // Se n for maior que 1, chama o método novamente com n-1 e preenche com o
            // caractere '-' mais uma iteração de t de t
            return repeticao(t, n - 1) + "-" + t;
        } else {
            // Caso contrário, retorna apenas o valor de t como String
            return String.valueOf(t);
        }
    }
}
