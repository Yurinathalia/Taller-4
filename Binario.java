import java.util.Scanner;

public class Binario {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite un número entero positivo: ");
        int numero = scanner.nextInt();

        String binario = ""; 

        if (numero == 0) {
            binario = "0";
        } else {
            while (numero > 0) {
                int residuo = numero % 2;     
                binario = residuo + binario;  
                numero = numero / 2;          
            }
        }

        System.out.println("En binario sería: " + binario);

        scanner.close();
    }
}
