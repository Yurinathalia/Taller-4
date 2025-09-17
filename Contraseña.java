import java.util.Random;
import java.util.Scanner;

public class Contraseña {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String mayusculas = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String minusculas = "abcdefghijklmnopqrstuvwxyz";
        String numeros = "0123456789";
        String simbolos = "!@#$%^&*()-_=+<>?";

        String caracteres = mayusculas + minusculas + numeros + simbolos;

        int longitud = 8;
        StringBuilder contrasena = new StringBuilder();

        Random random = new Random();

        for (int i = 0; i < longitud; i++) {
            int indice = random.nextInt(caracteres.length());
            contrasena.append(caracteres.charAt(indice));
        }

        System.out.println("Contraseña generada: " + contrasena.toString());

        scanner.close();
    }
}
