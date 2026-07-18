import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Emails {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        // Consome a quebra de linha
        scanner.nextLine();

        HashSet<String> emails = new HashSet<>();
        HashMap<String, Integer> dominios = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String email = scanner.nextLine();
            emails.add(email);
            // Adiciona no hashmap a substring contendo o domínio e a quantidade de vezes
            // que ele aparece +1. Se não existir, aplica default 0 e soma 1
            dominios.put(email.substring(email.indexOf('@')), dominios.getOrDefault(email, 0) + 1);
        }
        String dominio = scanner.nextLine();

        // Imprime a quantidade de e-mails diferentes e a quantidade de e-mails do domínio
        System.out.println("E-mails diferentes: " + emails.size() + "\nE-mails do domínio (" + dominio + "): "
                + dominios.get(dominio));

        scanner.close();
    }
}
