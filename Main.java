import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); // Para usar punto como separador decimal

        System.out.println("=================================");
        System.out.println("   Registro de Salida a Trotar   ");
        System.out.println("=================================\n");

        // Paso 1: Pedir la fecha
        System.out.print("Ingresa la fecha de hoy (ej: 2026-03-30): ");
        String fecha = scanner.nextLine();

        // Paso 2: Pedir la distancia en km
        System.out.print("Ingresa la distancia recorrida en km: ");
        double distancia = scanner.nextDouble();

        // Paso 3: Pedir el tiempo en minutos
        System.out.print("Ingresa el tiempo total en minutos: ");
        int tiempo = scanner.nextInt();

        // Manejo del salto de línea del Scanner al pasar de números a texto
        scanner.nextLine(); // Consumir el salto de línea pendiente

        // Paso 4: Pedir el estado del clima
        System.out.print("Ingresa el estado del clima (ej: soleado, nublado, lluvioso): ");
        String clima = scanner.nextLine();

        // Instanciar el objeto Entrenamiento con los datos ingresados
        Entrenamiento entrenamiento = new Entrenamiento(fecha, distancia, tiempo);

        // Calcular y mostrar el ritmo
        double ritmo = entrenamiento.calcularRitmo();
        System.out.println("\n>> Ritmo calculado: " + String.format("%.2f", ritmo) + " min/km");

        // Mostrar el resumen completo con el clima
        System.out.println();
        entrenamiento.imprimirResumen(clima);

        // Ejemplo de sobrecarga de constructor - crear otro entrenamiento solo con fecha
        System.out.println("\n>> Ejemplo de sobrecarga de constructor:");
        Entrenamiento futuroEntrenamiento = new Entrenamiento("2026-04-01");
        System.out.println("Entrenamiento futuro creado solo con fecha: " + futuroEntrenamiento.getFecha());
        System.out.println("Distancia pendiente de cargar: " + futuroEntrenamiento.getDistancia() + " km");

        // Ejemplo de método con parámetros adicionales
        System.out.println("\n>> Ejemplo de método con parámetro adicional:");
        double ritmoProyectado = entrenamiento.calcularRitmoProyectado(10.0);
        System.out.println("Ritmo proyectado para 10 km: " + String.format("%.2f", ritmoProyectado) + " min/km");

        scanner.close();
    }
}
