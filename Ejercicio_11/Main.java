import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = Integer.parseInt(sc.nextLine());

        if (edad < 0) {
            System.out.println("Edad no válida.");
        } else if (edad <= 12) {
            System.out.println("Clasificación: Niño");
        } else if (edad <= 17) {
            System.out.println("Clasificación: Adolescente");
        } else {
            System.out.println("Clasificación: Adulto");
        }

        sc.close();
    }
}
