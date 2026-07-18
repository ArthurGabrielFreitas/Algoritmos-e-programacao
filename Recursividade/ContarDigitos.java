import java.io.IOException;
import java.util.Scanner;

public class ContarDigitos {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int d = scanner.nextInt();

        // Imprime o retorno do método soma
        System.out.println(soma(n, d));

        scanner.close();
    }

    public static int soma(int n, int d) {
        if (n >= 10) {
            // Verifica se o último dígito é igual a d, se for soma 1 e chama o método
            // novamente sem o último dígito
            return n % 10 == d ? 1 + soma(n / 10, d) : soma(n / 10, d);
        } else
            // Se for o último dígito, verifica se é igual a d e retorna 1 ou 0
            return n % 10 == d ? 1 : 0;
    }
}
