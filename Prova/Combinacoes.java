import java.io.IOException;
import java.util.Scanner;

public class Combinacoes {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        System.out.println("Total de grupos = " + calculaCombinacao(n,k));

        scanner.close();
    }

    public static int calculaCombinacao(int n, int k) {
        return k == 1 ? n : n == k ? 1 : calculaCombinacao(n - 1, k - 1) + calculaCombinacao(n - 1, k);
    }
}
