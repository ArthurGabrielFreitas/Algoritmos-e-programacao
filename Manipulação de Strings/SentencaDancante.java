import java.io.IOException;
import java.util.Scanner;

public class SentencaDancante {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            String expressao = scanner.nextLine();
            
            System.out.println(String.valueOf(calculaExpressao(expressao)));
        }

        scanner.close();
    }

    public static String calculaExpressao(String expressao){
        String expressaoNova = "";
        boolean maiuscula = true;
        for (int i = 0; i < expressao.length(); i++) {
            if(Character.isLetter(expressao.charAt(i))){
                if(maiuscula){
                    expressaoNova += Character.toUpperCase(expressao.charAt(i));
                    maiuscula = false;
                } else {
                    expressaoNova += Character.toLowerCase(expressao.charAt(i));
                    maiuscula = true;
                }
            } else {
                expressaoNova += expressao.charAt(i);
            }
        }
        return expressaoNova;
    }
}
