import java.io.IOException;
import java.util.Scanner;

public class UmDoisTres {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        // Consome a quebra de linha após o número
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            String palavra = scanner.nextLine();

            System.out.println(adivinhacao(palavra));
        }

        scanner.close();
    }

    public static int adivinhacao(String palavra) {
        int numero = 0, um = 0, dois = 0;

        char[] letras = palavra.toCharArray();
        if (palavra.length() == 5) {
            numero = 3;
        } else {
            // Verifica letra por letra e adiciona pontos para cada número
            switch (letras[0]) {
                case 'o':
                    um++;
                    break;
                case 't':
                    dois++;
                    break;
                default:
                    break;
            }
            switch (letras[1]) {
                case 'n':
                    um++;
                    break;
                case 'w':
                    dois++;
                    break;
                default:
                    break;
            }
            switch (letras[2]) {
                case 'e':
                    um++;
                    break;
                case 'o':
                    dois++;
                    break;
                default:
                    break;
            }
        }
        numero = (um >= 2) ? 1 : (dois >= 2) ? 2 : numero;

        return numero;
    }
}
