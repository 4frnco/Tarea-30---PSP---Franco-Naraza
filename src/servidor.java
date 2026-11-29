import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class servidor {

    private static final int PUERTO = 6666;

    public static void main(String[] args) {

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {

            System.out.println("servidor iniciado en el puerto " + PUERTO);

            // esperamos nuevas conexiones continuamente
            while (true) {

                System.out.println("esperando clientes...");

                Socket cliente = servidor.accept();

                jugador partida = new jugador(cliente);

                partida.atenderCliente();

            }

        } catch (IOException e) {

            System.out.println("error en el servidor: " + e.getMessage());

        }
    }
}