import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class ZodiacoChines {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        // Inicialização do HashMap. Só é possível adicionar valores ao chamar new
        // HashMap<> com Map.of() até 10 valores, por isso não foi usado
        HashMap<Integer, String> signos = new HashMap<>();
        signos.put(0, "Macaco");
        signos.put(1, "Galo");
        signos.put(2, "Cão");
        signos.put(3, "Porco");
        signos.put(4, "Rato");
        signos.put(5, "Boi");
        signos.put(6, "Tigre");
        signos.put(7, "Coelho");
        signos.put(8, "Dragão");
        signos.put(9, "Serpente");
        signos.put(10, "Cavalo");
        signos.put(11, "Carneiro");

        for (int i = 0; i < n; i++) {
            int ano = scanner.nextInt();
            System.out.println(signos.get(ano % 12));
        }

        scanner.close();
    }
}
