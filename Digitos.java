import java.util.Scanner;

public class Digitos {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Escribe numeros enteros: ");
        String entrada = scanner.nextLine();

        String[] numeros = entrada.split(",");

        System.out.println("Has ingresado " + numeros.length + " números.");
        scanner.close();
    }

}