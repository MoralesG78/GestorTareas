import java.util.ArrayList;

public class GestorTareas {
    private ArrayList<Tarea> tareas = new ArrayList<>();
    private int contadorId = 1;

    public void agregarTarea(String descripcion) {
        Tarea nueva = new Tarea(contadorId++, descripcion);
        tareas.add(nueva);
        System.out.println("✔ Tarea agregada.");
    }

    public void listarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
            return;
        }
        for (Tarea t : tareas) {
            System.out.println(t);
        }
    }

    public void actualizarTarea(int id, String nuevaDescripcion) {
        for (Tarea t : tareas) {
            if (t.getId() == id) {
                t.setDescripcion(nuevaDescripcion);
                System.out.println("✔ Tarea actualizada.");
                return;
            }
        }
        System.out.println("❌ No se encontró la tarea.");
    }

    public void eliminarTarea(int id) {
        tareas.removeIf(t -> t.getId() == id);
        System.out.println("✔ Tarea eliminada.");
    }
}

