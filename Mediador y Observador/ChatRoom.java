// ==============================
// Archivo: ChatRoom.java
// Implementación concreta del Mediador
// ==============================
import java.util.ArrayList;
import java.util.List;

public class ChatRoom implements MediadorChat {
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Observador> observadores = new ArrayList<>();

    @Override
    public void enviarMensaje(String mensaje, Usuario remitente) {
        // mensajes de las funciones
        if (mensaje.startsWith("/privado")) {
            String[] partes = mensaje.split(" ", 3);
            if (partes.length >= 3) {
                String destinatario = partes[1];
                String msg = partes[2];
                enviarPrivado(msg, remitente, destinatario);
            } else {
                remitente.recibir("Comando privado inválido.", "Sistema");
            }
            return;
        }

        // Envia el mensaje a todos excepto al remitente
        for (Usuario u : usuarios) {
            if (u != remitente) {
                u.recibir(mensaje, remitente.getNombre()); // mensajes de las funciones
            }
        }
        notificarObservadores(mensaje, remitente);
    }

    @Override
    public void enviarPrivado(String mensaje, Usuario remitente, String destinatario) {
        // mensajes de las funciones
        for (Usuario u : usuarios) {
            if (u.getNombre().equalsIgnoreCase(destinatario)) {
                u.recibir("(Privado) " + mensaje, remitente.getNombre()); // mensajes de las funciones
                notificarObservadores("(Privado a " + destinatario + ") " + mensaje, remitente);
                return;
            }
        }
        remitente.recibir("Usuario " + destinatario + " no encontrado.", "Sistema"); // mensajes de las funciones
    }

    @Override
    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        System.out.println("[Sistema] Usuario " + usuario.getNombre() + " se unió al chat."); // mensajes de las funciones
    }

    @Override
    public void eliminarUsuario(Usuario usuario) {
        usuarios.remove(usuario);
        System.out.println("[Sistema] Usuario " + usuario.getNombre() + " salió del chat."); // mensajes de las funciones
    }

    // ==== Observadores ====
    public void agregarObservador(Observador obs) {
        observadores.add(obs);
    }

    private void notificarObservadores(String mensaje, Usuario remitente) {
        for (Observador obs : observadores) {
            obs.actualizar(remitente.getNombre(), mensaje); // mensajes de las funciones
        }
    }
}
