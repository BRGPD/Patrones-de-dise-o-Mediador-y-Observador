// ==============================
// Archivo: ChatLogger.java
// Observador que registra cada mensaje
// ==============================
public class ChatLogger implements Observador {
    @Override
    public void actualizar(String usuario, String mensaje) {
        System.out.println("[LOGGER] " + usuario + " escribió: \"" + mensaje + "\""); // mensajes de las funciones
    }
}
