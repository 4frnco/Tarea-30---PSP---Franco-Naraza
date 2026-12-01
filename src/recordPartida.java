public class recordPartida {

    private int mejoresIntentos = 0;
    private String mejorJugador = "";

    // sincronizamos la comprobacion y actualizacion del record
    public synchronized void actualizar(String nombre, int intentos) {

        if (mejoresIntentos == 0 || intentos < mejoresIntentos) {

            mejoresIntentos = intentos;
            mejorJugador = nombre;

        }
    }

    // sincronizamos la consulta del record
    public synchronized String consultar() {

        if (mejoresIntentos == 0) {

            return "OK Todavía no hay récord";

        }

        return "OK Récord: " + mejoresIntentos
                + " intentos (" + mejorJugador + ")";
    }
}