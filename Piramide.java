import java.util.Scanner;

public class Piramide {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce la altura de la pirámide: ");
        int altura = scanner.nextInt();

        for (int i = 1; i <= altura; i++) {
            int espacios = altura - i;
            int asteriscos = 2 * i - 1;

            for (int s = 0; s < espacios; s++) {
                System.out.print(" ");
            }

            for (int a = 0; a < asteriscos; a++) {
                System.out.print("*");
            }

            System.out.println();
        }
        scanner.close();
    }
}
