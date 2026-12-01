public class recordPartida {

    private int mejoresIntentos = 0;
    private String mejorJugador = "";

    // actualizamos el record si el jugador mejora el resultado
    public void actualizar(String nombre, int intentos) {

        if (mejoresIntentos == 0 || intentos < mejoresIntentos) {

            mejoresIntentos = intentos;
            mejorJugador = nombre;

        }
    }

    // consultamos el record actual
    public String consultar() {

        if (mejoresIntentos == 0) {

            return "OK Todavía no hay récord";

        }

        return "OK Récord: " + mejoresIntentos
                + " intentos (" + mejorJugador + ")";
    }
}