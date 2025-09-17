import java.util.Scanner;

public class Capicua {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número entero: ");
        long numero = scanner.nextLong();
        scanner.close();

        if (numero < 0) {
            System.out.println(numero + " NO es capicúa");
            return;
        }

        long original = numero;
        long invertido = 0;

        while (numero > 0) {
            int digito = (int) (numero % 10);
            invertido = invertido * 10 + digito;
            numero /= 10;
        }

        if (original == invertido) {
            System.out.println(original + " es capicúa");
        } else {
            System.out.println(original + " NO es capicúa");
        }
        scanner.close();
    }
}
