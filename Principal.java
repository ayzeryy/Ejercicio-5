public class Principal {
    private ControladorProcesos controlador;
    private Vista vista;

    public Principal() {
        controlador = new ControladorProcesos();
        vista = new Vista();
    }

    private void ejecutarPrograma() {
        boolean salir = false;
        Runnable[] acciones = new Runnable[] {
            ()  controlador.agregarProceso(vista.leerDatosProcesoCPU()), 
            ()  controlador.agregarProceso(vista.leerDatosProcesoIO()),  
            ()  controlador.agregarProceso(vista.leerDatosDaemon()),    
            ()  controlador.listarProcesos(),                            
            ()  controlador.ejecutarTodos(),                             
            ()  vista.mostrarMensaje("Cantidad de procesos: " + controlador.cantidadProcesos()), // opción 6
            ()  controlador.limpiarProcesos(),                           
            ()  {                                                        
                salir = true;
                vista.mostrarMensaje("Saliendo del programa...");
                vista.cerrar();
            }
        };

        while (!salir) {
            vista.mostrarMenu();
            int opcion = vista.leerOpcion();

            if (opcion >= 1 && opcion <= acciones.length) {
                acciones[opcion - 1].run();
                if (opcion == 8) salir = true;
            } else {
                vista.mostrarMensaje("Opción inválida. Intente nuevamente.");
            }
        }
    }

    public static void main(String[] args) {
        Principal programa = new Principal();
        programa.ejecutarPrograma();
    }
}
