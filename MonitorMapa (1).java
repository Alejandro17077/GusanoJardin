public class MonitorMapa extends Thread {

	private char[][] mapa;

	public MonitorMapa(char[][] mundo) {

		this.mapa = mundo;

	}

	public void run() {

		int r, c;

		int filas = mapa.length;

		int columnas = mapa[0].length;

		while (true) {

			try {

				synchronized (mapa) {

					if (HiloGusano.enEspera) {

						System.out.println("\n\n!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");

						System.out.println("El gusano esta en wait");

						System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");

						Thread.sleep(2000);

						mapa.notifyAll();

					} else {

						System.out.println("El gusano esta moviendose");

					}

					System.out.println("============================");

					for (r = 0; r < filas; r++) {

						for (c = 0; c < columnas; c++) {

							System.out.printf("%2c|", mapa[r][c]);

						}

						System.out.println("\n");

					}

				}

				sleep(200);

			} catch (InterruptedException e) {

				System.out.println("Interrupcion");

			}

		}

	}

}
