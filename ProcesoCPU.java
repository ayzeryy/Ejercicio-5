public class ProcesoCPU extends Proceso {
    private int operaciones;

    public ProcesoCPU(int pid, String nombre, int operaciones) {
        super(pid, nombre);
        this.operaciones = operaciones;
    }

    public int getOperaciones() {
        return operaciones;
    }

    public void setOperaciones(int operaciones) {
        this.operaciones = operaciones;
    }

    @Override
    public void ejecutar() {
        System.out.println("Ejecutando proceso CPU con " + operaciones + " operaciones.");
    }

    @Override
    public String toString() {
        return super.toString() + ", Operaciones: " + operaciones;
    }
}
