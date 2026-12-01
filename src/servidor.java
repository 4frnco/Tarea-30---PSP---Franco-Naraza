import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class servidor {

    private static final int PUERTO = 6666;

    public static void main(String[] args) {

        // creamos un record compartido entre todos los jugadores
        recordPartida recordCompartido = new recordPartida();

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {

            System.out.println("servidor iniciado en el puerto " + PUERTO);

            int contadorJugadores = 0;

            // esperamos nuevas conexiones continuamente
            while (true) {

                System.out.println("esperando clientes...");

                Socket cliente = servidor.accept();

                contadorJugadores++;

                jugador partida = new jugador(cliente, recordCompartido);

                // creamos un hilo para cada jugador
                Thread hilo = new Thread(partida,
                        "jugador-" + contadorJugadores);

                hilo.start();

            }

        } catch (IOException e) {

            System.out.println("error en el servidor: " + e.getMessage());

        }
    }
}