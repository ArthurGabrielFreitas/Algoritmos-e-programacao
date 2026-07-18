import java.io.IOException;
import java.util.Scanner;

public class Zero {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            int m = scanner.nextInt();
            int n = scanner.nextInt();
            scanner.nextLine();
            
            String resultado = calculaSemZeros(m, n);

            if(resultado.equals("0")) {
                break;
            } else {
                System.out.println(resultado);
            }
        }

        scanner.close();
    }

    public static String calculaSemZeros(int m, int n) {
        int soma = m+n;
        if (soma == 0) {
            return "0";
        }
        String somaStr = String.valueOf(soma);

        somaStr = somaStr.replace("0", "");
        
        return somaStr;
    }
}
