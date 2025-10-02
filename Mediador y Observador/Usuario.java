// ==============================
// Archivo: Usuario.java
// Representa a un usuario del chat
// ==============================
public class Usuario {
    private String nombre;
    private MediadorChat chat;

    public Usuario(String nombre, MediadorChat chat) {
        this.nombre = nombre;
        this.chat = chat;
    }

    public String getNombre() {
        return nombre;
    }

    // === Acciones del usuario ===
    public void enviar(String mensaje) {
        System.out.println("[" + nombre + " ENVÍA]: " + mensaje); // mensajes de las funciones
        chat.enviarMensaje(mensaje, this);
    }

    public void recibir(String mensaje, String remitente) {
        System.out.println("   --> " + nombre + " recibe de " + remitente + ": " + mensaje); // mensajes de las funciones
    }

    public void salir() {
        chat.eliminarUsuario(this); // mensajes de las funciones
    }
}
