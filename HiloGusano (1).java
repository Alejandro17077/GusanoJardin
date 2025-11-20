import java.util.Random;

public class HiloGusano extends Thread {

    public static boolean enEspera = false;

    private char[][] jardin;
    private int filas;
    private int columnas;
    private Random random;

    private int velocidad;
    private int vida;

    public HiloGusano(char[][] mundo) {
        this(mundo, 200, 20);
    }

    public HiloGusano(char[][] mundo, int velocidad, int vida) {
        this.jardin = mundo;
        this.filas = jardin.length;
        this.columnas = jardin[0].length;
        this.random = new Random();
        this.velocidad = velocidad;
        this.vida = vida;
    }

    @Override
    public void run() {

        int r = random.nextInt(filas);
        int c = random.nextInt(columnas);

        while (vida > 0) {
            try {
                synchronized (jardin) {
                    int intentos = 0;
                    boolean comio = false;

                    while (intentos < 2 && !comio) {
                        if (jardin[r][c] != 'W' && jardin[r][c] != 'C') {
                            jardin[r][c] = 'C';
                            comio = true;
                        } else {
                            intentos++;
                            r = random.nextInt(filas);
                            c = random.nextInt(columnas);
                        }
                    }

                    if (!comio) {
                        enEspera = true;
                        jardin.wait();
                        enEspera = false;
                    }
                }

                Thread.sleep(velocidad);

                synchronized (jardin) {
                    if (jardin[r][c] != 'C') {
                        jardin[r][c] = 'W';
                    }
                }

                r = random.nextInt(filas);
                c = random.nextInt(columnas);
                vida--;

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        synchronized (jardin) {
            System.out.println("\n\n#########################################");
            System.out.println("#      R.I.P. - EL GUSANO HA MUERTO     #");
            System.out.println("#########################################\n");
        }
    }
}
