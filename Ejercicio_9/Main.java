import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int a = Integer.parseInt(sc.nextLine());

        System.out.print("Ingrese el segundo número: ");
        int b = Integer.parseInt(sc.nextLine());

        System.out.print("Ingrese el tercer número: ");
        int c = Integer.parseInt(sc.nextLine());

        int mayor = a;
        if (b > mayor) mayor = b;
        if (c > mayor) mayor = c;

        System.out.println("El número mayor es: " + mayor);

        sc.close();
    }
}
