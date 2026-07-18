import java.io.IOException;
import java.util.Scanner;

public class Cifra {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        // Consome a quebra de linha após o número
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            String palavra = scanner.nextLine();
            int deslocamento = scanner.nextInt();
            // Consome a quebra de linha após o número
            scanner.nextLine(); 

            System.out.println(cifra(palavra, deslocamento));
        }

        scanner.close();
    }

    public static String cifra(String palavra, int deslocamento) {
        String palavraCifrada = "";
        for (int i = 0; i < palavra.length(); i++) {
            palavraCifrada += (int) palavra.charAt(i) - deslocamento >= 65? 
                (char) (palavra.charAt(i) - deslocamento) : (char) (palavra.charAt(i) + 26 - deslocamento);
        }
        
        return palavraCifrada;
    }
}
