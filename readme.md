# Tarea 30 - Adivina el número multicliente
Franco Naraza

## Descripción

Esta tarea consiste en ampliar el programa Adivina el número
de la tarea 28 para permitir que varios jugadores puedan
jugar simultáneamente.

Cada jugador tiene su propio hilo, número secreto y contador
de intentos.

El servidor también almacena un récord compartido, que
corresponde al jugador que ha acertado el número utilizando
la menor cantidad de intentos.

La comunicación se realiza mediante el protocolo TCP.

## Estructura del proyecto

- cliente.java: establece la conexión con el servidor,
  solicita el nombre y permite enviar números y comandos.
- servidor.java: acepta las conexiones y crea un hilo
  independiente para cada jugador.
- jugador.java: gestiona la identificación y la partida
  de cada jugador mediante Runnable.
- recordPartida.java: almacena y gestiona el récord
  compartido entre todos los jugadores.

## Configuración

- Protocolo: TCP.
- Dirección: localhost.
- Puerto: 6666.
- Codificación: UTF-8.
- Rango de números: del 1 al 100.
- Un hilo independiente por cada jugador.

## Protocolo de comunicación

El cliente y el servidor intercambian mensajes de texto
separados por saltos de línea.

| Mensaje del cliente | Respuesta del servidor |
| --- | --- |
| HOLA nombre | OK Hola, nombre |
| Número inferior al secreto | MAYOR |
| Número superior al secreto | MENOR |
| Número correcto | ACIERTO en N intentos |
| RECORD | OK Récord: N intentos (nombre) |
| RECORD sin récord registrado | OK Todavía no hay récord |
| ADIOS | OK Hasta luego |
| Comando antes de identificarse | ERR Identifícate con HOLA |
| Comando incorrecto | ERR Comando no válido |

Los números fuera del rango permitido también reciben
el mensaje ERR Comando no válido.

Los comandos incorrectos y las consultas del récord
no se contabilizan como intentos.

## Funcionamiento

1. Se ejecuta el servidor.
2. Los clientes establecen una conexión TCP.
3. El servidor crea un hilo independiente para cada jugador.
4. Cada jugador se identifica mediante el comando HOLA.
5. Cada partida tiene su propio número secreto y contador
   de intentos.
6. Los jugadores introducen números para intentar acertar.
7. El servidor responde indicando si el número es mayor,
   menor o correcto.
8. Cuando un jugador acierta, se comprueba si ha mejorado
   el récord compartido.
9. Los jugadores pueden consultar el récord mediante RECORD.
10. La partida termina al acertar, escribir ADIOS o cerrar
    la conexión.

## Gestión de hilos

Se utiliza Runnable en la clase jugador para definir
el funcionamiento de cada partida.

El servidor crea un objeto Thread por cada conexión
y utiliza start() para iniciar su ejecución.

De esta manera, los jugadores pueden jugar simultáneamente
sin esperar a que los demás terminen sus partidas.

## Récord compartido

El servidor crea una única instancia de la clase
recordPartida y se la proporciona a todos los jugadores.

Esta clase almacena el nombre del jugador y el menor
número de intentos registrado.

Se utiliza synchronized en los métodos actualizar()
y consultar() para evitar problemas de concurrencia.

La comparación y actualización del récord se realizan
dentro del mismo método sincronizado.

Si dos jugadores aciertan simultáneamente, el récord
conserva el resultado con menos intentos.

En caso de empate, se mantiene el primer récord registrado.

El récord permanece almacenado mientras el servidor
está en ejecución.

## Control de errores

Se utiliza NumberFormatException para controlar los mensajes
que no pueden convertirse en números enteros.

También se comprueba que los números introducidos estén
comprendidos entre 1 y 100.

Las desconexiones se controlan mediante readLine(),
SocketException e IOException, evitando mostrar trazas
de excepciones cuando un cliente cierra la conexión.

Cada conexión se gestiona en su propio hilo, por lo que
la desconexión de un jugador no afecta al resto.

Los recursos se cierran mediante try-with-resources.

## Pruebas realizadas

### Tres jugadores simultáneos

Para comprobar el funcionamiento multicliente se utilizan
tres terminales independientes conectadas al servidor.

Como utilizo Windows, las conexiones se realizan mediante
Ncat, utilizando el siguiente comando:

```powershell
ncat localhost 6666
```

![01.png](capturas/01.png)

### Partida jugada con nc

Se realiza una partida mediante Ncat y se consulta
el récord desde otro jugador conectado.



![02.png](capturas/02.png)

### Comprobación del récord

Se realizan partidas con diferentes cantidades de intentos
para comprobar que el servidor conserva el mejor resultado.

![03.png](capturas/03.png)

### Identificación y comandos incorrectos

Se comprueba que los jugadores deben identificarse
mediante HOLA antes de poder jugar.

También se comprueba el funcionamiento de los comandos
incorrectos y del comando ADIOS.

![04.png](capturas/04.png)

### Desconexión inesperada

Se comprueba el cierre de una conexión pulsando Ctrl+C
desde Ncat.

El servidor debe gestionar la desconexión sin mostrar
ninguna traza de excepción y permitir que los demás
jugadores continúen jugando.

![05.png](capturas/05.png)


## Declaración del uso de la IA

He utilizado ChatGPT como herramienta de apoyo para organizar las ideas, identificar qué partes del código de la práctica anterior podía reutilizar y orientar la implementación de las nuevas funcionalidades.

**Prompt utilizado:**

>Teniendo en cuenta el código de mi práctica anterior y el enunciado de la nueva tarea, ¿desde dónde debería partir, qué partes del código puedo reutilizar y en qué orden debería implementar las nuevas funcionalidades?