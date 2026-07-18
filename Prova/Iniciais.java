import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Iniciais {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        String nome = scanner.nextLine();

        System.out.println(extraiIniciais(nome));

        scanner.close();
    }

    public static String extraiIniciais(String nome) {
        // Cria um conjunto imutável de conectivos para ignorar
        Set<String> conectivos = Set.of("de", "do", "da", "dos", "das", "e", "i");

        // Cria uma lista para armazenar as iniciais
        // Utilizando ArrayList pois o tamanho e o conteúdo é variável
        List<String> iniciais = new ArrayList<>();
        for (String parte : nome.split(" ")) {
            if (!parte.isEmpty() && !conectivos.contains(parte.toLowerCase())) {
                // Adiociona a inicial maiúscula da parte do nome
                iniciais.add(parte.toUpperCase().substring(0, 1));
            }
        }

        // Retorna as iniciais com ponto entre elas
        return String.join(".", iniciais);
    }
}
