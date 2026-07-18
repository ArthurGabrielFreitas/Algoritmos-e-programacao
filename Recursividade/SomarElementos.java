import java.io.IOException;
import java.util.Scanner;

public class SomarElementos {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        int[] vet = new int[t];

        for (int i = 0; i < t; i++) {
            vet[i] = scanner.nextInt();
        }
        
        // Imprime o retorno do método soma
        System.out.println(soma(vet, 0));

        scanner.close();
    }

    public static int soma(int[] vet, int posicao) {
        if (posicao < vet.length - 1) {
            // Soma recursivamente o elemento atual com o próximo
            return vet[posicao] + soma(vet, posicao + 1);
        } else {
            // Se for o último elemento, retorna ele
            return vet[posicao];
        }
    }
}
