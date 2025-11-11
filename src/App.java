public class App {
    public static void main(String[] args) throws Exception {
        int altura = 0;
        int espacio = 0;
        boolean correcto = false;
        do {
            altura = Integer.parseInt(System.console().readLine("Introduzca la altura (5 como mínimo): "));
            espacio = Integer.parseInt(
                    System.console().readLine("Introduzca el número de espacios entre los números (1 como mínimo): "));

            if (altura < 5 || espacio < 1)
                System.out.println("Introduce un numero uan altura como minimo de 5 y espacios como minimo de 1");
            else
                correcto = true;

        } while (!correcto);
        int ancho = 4 + espacio;

        for (int i = 1; i <= altura; i++) {
            System.out.print("*");
            for (int j = 1; j <= ancho; j++) {
                if (j <= espacio) {
                    System.out.print(" ");
                } else if (i == 1 && j <= espacio + 4 || i == 3 && j <= espacio + 4
                        || i == altura && j >= 2 && j <= espacio + 4) {
                    System.out.print("*");
                } else if (i == 2 && j == espacio + 1) {
                    System.out.print("*");
                } else if (j == ancho && i != 1 && i != 3 && i != 2 && i != altura) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            for (int j = 1; j <= ancho; j++) {
                if (j <= espacio) {
                    System.out.print(" ");
                } else if (i == 1 && j <= espacio + 4 || i == 3 && j <= espacio + 4
                        || i == altura && j >= 2 && j <= espacio + 4) {
                    System.out.print("*");
                } else if (i == 2 && j == espacio + 1) {
                    System.out.print("*");
                } else if (j == ancho && i != 1 && i != 3 && i != 2 && i != altura) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
