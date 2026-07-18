import java.io.IOException;
import java.util.Scanner;

public class SomaRecursivaDigitos {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        while(n>10){
            n = soma(n);
        }

        // Imprime o retorno do método soma
        System.out.println(n);

        scanner.close();
    }

    public static int soma(int n) {
        // Ternário para verificar se n é menor que 10
        // Se for, retorna n, senão retorna o último dígito mais a soma dos demais
        // dígitos
        return n < 10 ? n : n % 10 + soma(n / 10);
    }
}
