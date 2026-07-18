import java.io.IOException;
import java.util.Scanner;

public class SomaImpares {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        // Se n for par, o vetor terá tamanho igual à metade de n, senão, metade mais 1
        int[] vet = new int[n % 2 == 0 ? n / 2 : n / 2 + 1];
        // Como o valor mínimo de n é 1, podemos iniciar a expressão com "1"
        String expressao = "1";

        int soma = soma(n, vet);

        for(int i=1; i<vet.length; i++){
            expressao += " + " + vet[i];
        }

        expressao += " = " + soma;

        // Imprime o retorno do método soma
        System.out.println(expressao);

        scanner.close();
    }

    public static int soma(int n, int[] vet) {
        if (n > 0) {
            if (n % 2 == 1) {
                // Se for ímpar, insere no vetor e soma com o próximo ímpar
                vet[(n / 2)] = n;
                return n + soma(n - 2, vet);
            } else {
                // Se for par, apenas chama o método novamente com o próximo ímpar
                return soma(n - 1, vet);
            }
        } else {
            return 0;
        }
    }
}
