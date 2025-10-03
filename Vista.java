import java.util.Scanner;

public class Vista {
    private Scanner scanner;

    public Vista() {
        scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        System.out.println("\n===== MENU PRINCIPAL =====");
        System.out.println("1. Agregar Proceso CPU");
        System.out.println("2. Agregar Proceso IO");
        System.out.println("3. Agregar Proceso Daemon");
        System.out.println("4. Listar Procesos");
        System.out.println("5. Ejecutar Todos los Procesos");
        System.out.println("6. Cantidad de Procesos");
        System.out.println("7. Limpiar Procesos");
        System.out.println("8. Salir");
        System.out.print("Seleccione una opción: ");
    }

    public int leerOpcion() {
        int opcion;
        try {
            opcion = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            opcion = -1;
        }
        return opcion;
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public ProcesoCPU leerDatosProcesoCPU() {
        System.out.print("Ingrese PID: ");
        int pid = Integer.parseInt(scanner.nextLine());
        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese número de operaciones: ");
        int operaciones = Integer.parseInt(scanner.nextLine());
        return new ProcesoCPU(pid, nombre, operaciones);
    }

    public ProcesoIO leerDatosProcesoIO() {
        System.out.print("Ingrese PID: ");
        int pid = Integer.parseInt(scanner.nextLine());
        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese dispositivo: ");
        String dispositivo = scanner.nextLine();
        return new ProcesoIO(pid, nombre, dispositivo);
    }

    public ProcesoDaemon leerDatosDaemon() {
        System.out.print("Ingrese PID: ");
        int pid = Integer.parseInt(scanner.nextLine());
        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese servicio: ");
        String servicio = scanner.nextLine();
        return new ProcesoDaemon(pid, nombre, servicio);
    }

    public void cerrar() {
        scanner.close();
    }
}
