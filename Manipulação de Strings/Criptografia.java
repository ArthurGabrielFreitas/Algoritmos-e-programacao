import java.util.Scanner;

public class Criptografia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Lê a quantidade de testes
        int testes = scanner.nextInt();
        // Consome o restante da linha, se houver
        scanner.nextLine();

        for (int k = 0; k < testes; k++) {
            String palavraDigitada = scanner.nextLine();
            // Cria um vetor de char do tamanho da palavra digitada
            char[] vetorAux = new char[palavraDigitada.length()];
            // percorre a palavra
            for (int i = 0; i < palavraDigitada.length(); i++) {
                // Verifica se é uma letra
                if (Character.isLetter(palavraDigitada.charAt(i))) {
                    // Move a cifra 3 caracteres para a direita e já insere ao inverso, que seria o
                    // segundo passo
                    vetorAux[palavraDigitada.length() - i - 1] = (char) (palavraDigitada.charAt(i) + 3);
                } else {
                    // Se não for letra, insere o caractere
                    vetorAux[palavraDigitada.length() - i - 1] = palavraDigitada.charAt(i);
                }
            }
            for (int j = 0; j < vetorAux.length; j++) {
                // Arredonda para baixo para truncar, já que sempre será um número positivo
                if (j >= Math.floor(vetorAux.length / 2)) {
                    vetorAux[j] = (char) (vetorAux[j] - 1);
                }
            }
            System.out.println(vetorAux);
        }
        scanner.close();
    }
}
