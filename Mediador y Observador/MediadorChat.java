// ==============================
// Archivo: MediadorChat.java
// Interfaz del Mediador
// ==============================
public interface MediadorChat {
    void enviarMensaje(String mensaje, Usuario remitente);
    void enviarPrivado(String mensaje, Usuario remitente, String destinatario);
    void registrarUsuario(Usuario usuario);
    void eliminarUsuario(Usuario usuario);
}
