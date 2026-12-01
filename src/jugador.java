import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class jugador implements Runnable {

    private final Socket cliente;
    private final recordPartida recordCompartido;

    public jugador(Socket cliente, recordPartida recordCompartido) {

        this.cliente = cliente;
        this.recordCompartido = recordCompartido;

    }

    @Override
    public void run() {

        String nombreHilo = Thread.currentThread().getName();

        try (Socket conexion = cliente;
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(conexion.getInputStream(),
                             StandardCharsets.UTF_8));
             PrintWriter salida = new PrintWriter(
                     new OutputStreamWriter(conexion.getOutputStream(),
                             StandardCharsets.UTF_8), true)) {

            System.out.println(nombreHilo + ": cliente conectado: "
                    + conexion.getInetAddress());

            // generamos un numero secreto para cada partida
            Random aleatorio = new Random();
            int numeroSecreto = aleatorio.nextInt(100) + 1;

            int intentos = 0;
            String nombre = "";
            boolean identificado = false;

            System.out.println(nombreHilo + ": numero secreto generado");

            while (true) {

                String mensaje = entrada.readLine();

                // comprobamos si el cliente ha cerrado la conexion
                if (mensaje == null) {

                    System.out.println(nombreHilo + ": cliente desconectado");
                    break;

                }

                mensaje = mensaje.trim();

                System.out.println(nombreHilo + ": mensaje recibido: " + mensaje);

                // comprobamos si el jugador se ha identificado
                if (!identificado) {

                    if (mensaje.startsWith("HOLA ")) {

                        nombre = mensaje.substring(5).trim();

                        if (!nombre.isEmpty()) {

                            identificado = true;

                            salida.println("OK Hola, " + nombre);

                            System.out.println(nombreHilo
                                    + ": jugador identificado: " + nombre);

                        } else {

                            salida.println("ERR Identifícate con HOLA");

                        }

                    } else {

                        salida.println("ERR Identifícate con HOLA");

                    }

                    continue;

                }

                // comprobamos si el cliente quiere consultar el record
                if (mensaje.equalsIgnoreCase("RECORD")) {

                    salida.println(recordCompartido.consultar());
                    continue;

                }

                // comprobamos si el cliente quiere salir
                if (mensaje.equalsIgnoreCase("ADIOS")) {

                    salida.println("OK Hasta luego");
                    break;

                }

                int numero;

                // comprobamos que el mensaje sea un numero
                try {

                    numero = Integer.parseInt(mensaje);

                } catch (NumberFormatException e) {

                    salida.println("ERR Comando no válido");
                    continue;

                }

                // validamos el rango del numero
                if (numero < 1 || numero > 100) {

                    salida.println("ERR Comando no válido");
                    continue;

                }

                // contamos solamente los intentos validos
                intentos++;

                // comparamos el numero con el numero secreto
                if (numero < numeroSecreto) {

                    salida.println("MAYOR");

                } else if (numero > numeroSecreto) {

                    salida.println("MENOR");

                } else {

                    // actualizamos el record compartido
                    recordCompartido.actualizar(nombre, intentos);

                    salida.println("ACIERTO en " + intentos + " intentos");

                    System.out.println(recordCompartido.consultar());

                    break;

                }
            }

        } catch (SocketException e) {

            System.out.println(nombreHilo
                    + ": conexion interrumpida por el cliente");

        } catch (IOException e) {

            System.out.println(nombreHilo
                    + ": error de comunicacion: " + e.getMessage());

        } finally {

            // mostramos la finalizacion de la partida
            System.out.println(nombreHilo + ": partida finalizada");

        }
    }
}