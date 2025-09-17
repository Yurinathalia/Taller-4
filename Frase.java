import java.util.Scanner;

public class Frase{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Escribe una frase: ");
        String frase = scanner.nextLine();

        String[] palabras = frase.trim().split("\\s+");
        int cantidadPalabras = (frase.trim().isEmpty()) ? 0 : palabras.length;

        int cantidadLetras = 0;
        for (var c : frase.toCharArray()) {
            if (Character.isLetter(c)) {
                cantidadLetras++;
            }
        }

        int cantidadEspacios = 0;
        for (char c : frase.toCharArray()) {
            if (c == ' ') {
                cantidadEspacios++;
            }
        }

        System.out.println("\n--- Análisis de la frase ---");
        System.out.println("Cantidad de palabras: " + cantidadPalabras);
        System.out.println("Cantidad de letras: " + cantidadLetras);
        System.out.println("Cantidad de espacios: " + cantidadEspacios);

        scanner.close();
    }
}