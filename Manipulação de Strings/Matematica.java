import java.io.IOException;
import java.util.Scanner;

public class Matematica {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            String expressao = scanner.next();

            System.out.println(String.valueOf(calculaExpressao(expressao)));
        }

        scanner.close();
    }

    public static int calculaExpressao(String expressao){
        int resultado = 0;
        
        char[] digitos = expressao.toCharArray();

        if(digitos[0] == digitos[2]){
            // Necessário converter de char para String e depois para int
            resultado = Integer.parseInt(String.valueOf(digitos[0])) * Integer.parseInt(String.valueOf(digitos[2]));
        } else if (Character.isUpperCase(digitos[1])){
            resultado = Integer.parseInt(String.valueOf(digitos[2])) - Integer.parseInt(String.valueOf(digitos[0]));
        } else if (Character.isLowerCase(digitos[1])){
            resultado = Integer.parseInt(String.valueOf(digitos[0])) + Integer.parseInt(String.valueOf(digitos[2]));
        }

        return resultado;
    }
}
