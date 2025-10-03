public class ProcesoDaemon extends Proceso {
    private String servicio;

    public ProcesoDaemon(int pid, String nombre, String servicio) {
        super(pid, nombre);
        this.servicio = servicio;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    @Override
    public void ejecutar() {
        System.out.println("Ejecutando proceso Daemon del servicio: " + servicio);
    }

    @Override
    public String toString() {
        return super.toString() + ", Servicio: " + servicio;
    }
}
