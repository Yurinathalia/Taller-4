import java.util.Scanner;

public class Perfecto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un número entero positivo: ");
        int numero = scanner.nextInt();

        int Divisores = 0;

        for (int i = 1; i <= numero / 2; i++) {
            if (numero % i == 0) {
                Divisores += i;
            }
        }

        if (Divisores == numero) {
            System.out.println(numero + " es un número perfecto.");
        } else {
            System.out.println(numero + " NO es un número perfecto.");
        }

        scanner.close();
    }
}
