// ==============================
// Archivo: ChatStats.java
// Otro Observador: cuenta mensajes enviados
// ==============================
import java.util.HashMap;
import java.util.Map;

public class ChatStats implements Observador {
    private Map<String, Integer> contador = new HashMap<>();

    @Override
    public void actualizar(String usuario, String mensaje) {
        contador.put(usuario, contador.getOrDefault(usuario, 0) + 1);
    }

    public void mostrarEstadisticas() {
        System.out.println("\n===== ESTADÍSTICAS DEL CHAT ====="); // mensajes de las funciones
        for (String usuario : contador.keySet()) {
            System.out.println(usuario + " envió " + contador.get(usuario) + " mensajes."); // mensajes de las funciones
        }
    }
}
