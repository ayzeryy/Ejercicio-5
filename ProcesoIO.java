public class ProcesoIO extends Proceso {
    private String dispositivo;

    public ProcesoIO(int pid, String nombre, String dispositivo) {
        super(pid, nombre);
        this.dispositivo = dispositivo;
    }

    public String getDispositivo() {
        return dispositivo;
    }

    public void setDispositivo(String dispositivo) {
        this.dispositivo = dispositivo;
    }

    @Override
    public void ejecutar() {
        System.out.println("Ejecutando proceso de I/O en el dispositivo: " + dispositivo);
    }

    @Override
    public String toString() {
        return super.toString() + ", Dispositivo: " + dispositivo;
    }
}
