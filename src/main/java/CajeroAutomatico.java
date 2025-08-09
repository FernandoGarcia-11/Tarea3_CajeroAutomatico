import java.util.ArrayList;
import java.util.Scanner;

public class CajeroAutomatico {

    // Muestra el menú de opciones
    public static void mostrarMenu() {
        System.out.println("\n1. Consultar saldo");
        System.out.println("2. Depositar dinero");
        System.out.println("3. Retirar dinero");
        System.out.println("4. Salir");
        System.out.print("Opción: ");
    }

    // Consulta el saldo y lo muestra en pantalla
    public static void consultarSaldo(double saldo, ArrayList<String> historial) {
        System.out.printf("Su saldo actual es: Q%.2f%n", saldo);
        historial.add("Consulta de saldo");
    }

    // Deposita dinero en el saldo
    public static void depositarDinero(double[] saldo, ArrayList<String> historial) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el monto a depositar: Q");
        double monto = sc.nextDouble();
        saldo[0] += monto; // sumamos al saldo
        historial.add("Depósito de Q" + String.format("%.2f", monto));
        System.out.println("Depósito realizado.");
    }

    // Retira dinero del saldo si hay suficiente
    public static void retirarDinero(double[] saldo, ArrayList<String> historial) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el monto a retirar: Q");
        double monto = sc.nextDouble();
        if (monto <= saldo[0]) { // validamos si hay suficiente dinero
            saldo[0] -= monto;
            historial.add("Retiro de Q" + String.format("%.2f", monto));
            System.out.println("Retiro realizado.");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    // Controla el flujo principal del programa
    public static void iniciarSesion() {
        Scanner sc = new Scanner(System.in);
        double[] saldo = {32000.00}; // usamos arreglo para simular paso por referencia
        ArrayList<String> historial = new ArrayList<>(); // guarda las transacciones

        System.out.println("Bienvenido al Cajero Automático");

        int opcion;
        do {
            mostrarMenu();
            opcion = sc.nextInt();

            if (opcion == 1) consultarSaldo(saldo[0], historial);
            else if (opcion == 2) depositarDinero(saldo, historial);
            else if (opcion == 3) retirarDinero(saldo, historial);
            else if (opcion != 4) System.out.println("Opción inválida.");

        } while (opcion != 4);

        // Mostrar historial al salir
        System.out.println("\n--- Historial de transacciones ---");
        for (String t : historial) {
            System.out.println(t);
        }
    }

    public static void main(String[] args) {
        iniciarSesion();
    }
}
