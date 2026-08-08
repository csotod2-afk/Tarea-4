public class Main {
    public static void main(String[] args) {

        // Arreglo de tipo Vehiculo, guardando objetos Carro y Moto (polimorfismo)
        Vehiculo[] vehiculos = {
            new Carro("Toyota", "Corolla", 2022, 4),
            new Moto("Yamaha", "FZ", 2021, 150),
            new Carro("Mazda", "3", 2023, 2)
        };

        for (Vehiculo v : vehiculos) {
            v.mostrarDatos();
            System.out.println("-------------------------");
        }
    }
}