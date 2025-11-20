/* Aunque mi parte del proyecto era únicamente implementar el Main con menú de configuración, fue necesario realizar ajustes mínimos en las clases existentes para que el menú funcionara correctamente. Los cambios fueron estos:

1. Main.java

Se agregó un menú interactivo con Scanner para permitir al usuario elegir:

Número de filas del jardín

Número de columnas

Velocidad del gusano

Vida inicial

Se creó el mapa de forma dinámica según los valores ingresados.

Se agregaron los hilos usando los parámetros configurados.

Se añadió monitor.setDaemon(true) para que el programa finalice cuando el gusano muere.

2. HiloGusano.java

Se modificó únicamente lo necesario para que funcionara con el menú:

Se agregó un constructor adicional que recibe:
HiloGusano(char[][], int velocidad, int vida)

Se añadieron las variables velocidad y vida como atributos.

Thread.sleep() ahora usa la velocidad configurada por el usuario.

La vida inicial del gusano ahora depende del valor ingresado en el menú (ya no es fija en 20).

3. MonitorMapa.java

No se hicieron cambios en su funcionamiento interno.

Solo se integró correctamente al nuevo Main y se utiliza como hilo daemon.*/

import java.util.Scanner; 

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n\n\t\t Menu configuracion jardin y gusano.\n");

        System.out.print("\nIngresa numero de filas del jardin: ");
        int filas = sc.nextInt();

        System.out.print("\nIngresa numero de columnas del jardin: ");
        int columnas = sc.nextInt();

        System.out.print("\nVelocidad del gusano: ");
        int velocidad = sc.nextInt();

        System.out.print("\nVida inicial del gusano: ");
        int vida = sc.nextInt();

        char[][] mapa = new char[filas][columnas];

        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < columnas; c++) {
                mapa[r][c] = '*';
            }
        }

        HiloGusano gus = new HiloGusano(mapa, velocidad, vida);
        MonitorMapa monitor = new MonitorMapa(mapa);

        monitor.setDaemon(true);

        gus.start();
        monitor.start();

        sc.close();
    }
}
