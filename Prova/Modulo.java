import java.io.IOException;
import java.util.Scanner;

public class Modulo {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        int y = scanner.nextInt();

        System.out.println("O MOD de (" + x + "," + y + ") = " + calculaModulo(x, y));

        scanner.close();
    }

    public static int calculaModulo(int x, int y) {
        return x == y ? 0 : x < y ? x : calculaModulo(x - y, y);
    }
}
