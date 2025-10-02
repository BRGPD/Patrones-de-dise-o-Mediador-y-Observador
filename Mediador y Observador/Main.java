// ==============================
// Archivo: Main.java
// ==============================
public class Main {
    public static void main(String[] args) {
        // Creamos la sala de chat (Mediador)
        ChatRoom chat = new ChatRoom();

        // Creamos los observadores
        ChatLogger logger = new ChatLogger();   // registra mensajes
        ChatStats stats = new ChatStats();      // cuenta mensajes
        chat.agregarObservador(logger);
        chat.agregarObservador(stats);

        // Creamos usuarios
        Usuario ana = new Usuario("Ana", chat);
        Usuario luis = new Usuario("Luis", chat);
        Usuario marta = new Usuario("Marta", chat);

        chat.registrarUsuario(ana);   // mensajes de las funciones
        chat.registrarUsuario(luis);  // mensajes de las funciones
        chat.registrarUsuario(marta); // mensajes de las funciones

        // Conversación simulada
        ana.enviar("Hola a todos!");                       // mensajes de las funciones
        luis.enviar("Qué tal, Ana?");                      // mensajes de las funciones
        marta.enviar("Buenas! Yo también estoy aquí.");    // mensajes de las funciones
        ana.enviar("/privado Luis Oye, luego me pasas los apuntes?"); // mensajes de las funciones
        luis.enviar("Claro, no hay problema.");            // mensajes de las funciones
        marta.enviar("Yo puedo ayudar también.");          // mensajes de las funciones

        // Marta sale del chat
        marta.salir(); // mensajes de las funciones

        // Ana y Luis siguen hablando
        ana.enviar("Genial, hagamos un grupo de estudio."); // mensajes de las funciones
        luis.enviar("Perfecto, me parece bien.");           // mensajes de las funciones

        // Mostramos estadísticas al final
        stats.mostrarEstadisticas(); // mensajes de las funciones
    }
}
