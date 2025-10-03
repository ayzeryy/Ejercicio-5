import java.util.ArrayList;

public class ControladorProcesos {
    private ArrayList<Proceso> procesos;

    public ControladorProcesos() {
        procesos = new ArrayList<>();
    }

    public void agregarProceso(Proceso proceso) {
        procesos.add(proceso);
    }

    public void ejecutarTodos() {
        if (procesos.isEmpty()) {
            System.out.println("No hay procesos para ejecutar.");
        } else {
            for (Proceso p : procesos) {
                p.ejecutar();
            }
        }
    }

    public void listarProcesos() {
        if (procesos.isEmpty()) {
            System.out.println("No hay procesos registrados.");
        } else {
            for (Proceso p : procesos) {
                System.out.println(p);
            }
        }
    }

    public int cantidadProcesos() {
        return procesos.size();
    }

    public void limpiarProcesos() {
        procesos.clear();
        System.out.println("Se han eliminado todos los procesos.");
    }
}
