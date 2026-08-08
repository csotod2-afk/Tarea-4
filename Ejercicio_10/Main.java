import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] numeros = new double[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            numeros[i] = Double.parseDouble(sc.nextLine());
        }

        double suma = 0;
        double mayor = numeros[0];
        double menor = numeros[0];

        for (double n : numeros) {
            suma += n;
            if (n > mayor) mayor = n;
            if (n < menor) menor = n;
        }

        double promedio = suma / numeros.length;

        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);

        sc.close();
    }
}
