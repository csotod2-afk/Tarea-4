import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese el primer número (dividendo): ");
            int a = Integer.parseInt(sc.nextLine());

            System.out.print("Ingrese el segundo número (divisor): ");
            int b = Integer.parseInt(sc.nextLine());

            int resultado = a / b;
            System.out.println("Resultado: " + resultado);

        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir entre cero.");
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar números enteros válidos.");
        } finally {
            sc.close();
        }
    }
}
