import java.io.IOException;
import java.util.Scanner;

public class LED {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            String numero = scanner.next();

            System.out.println(String.valueOf(calculaLEDs(numero)) + " leds");
        }

        scanner.close();
    }

    public static int calculaLEDs(String numero){
        int totalLEDs = 0;
        for (int i = 0; i < numero.length(); i++) {
            switch (numero.charAt(i)) {
                case '1': totalLEDs += 2;
                    break;
                case '2': totalLEDs += 5;
                    break;
                case '3': totalLEDs += 5;
                    break;
                case '4': totalLEDs += 4;
                    break;
                case '5': totalLEDs += 5;
                    break;
                case '6': totalLEDs += 6;
                    break;
                case '7': totalLEDs += 3;
                    break;
                case '8': totalLEDs += 7;
                    break;
                case '9': totalLEDs += 6;
                    break;
                case '0': totalLEDs += 6;
                    break;
                default:
                    break;
            }
        }
        return totalLEDs;
    }
}
