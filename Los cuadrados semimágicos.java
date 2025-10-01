import java.util.Scanner;

/**
 *
 * @author otero
 */
public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);   
        int N = teclado.nextInt();
        teclado.nextLine();
        int[][] arreglo = new int[N][N];
        
        for (int i = 0; i < arreglo.length; i++) {
            String linea = teclado.nextLine();
            String[] NUMs = linea.split(" ");
            for (int j = 0; j < arreglo.length; j++) {
                arreglo[i][j] = Integer.parseInt(NUMs[j]);
            }
        }
        int sumaObjetivo = 0;
        for (int j = 0; j < N; j++) {
            sumaObjetivo += arreglo[0][j];
        }
        boolean esMagica = true;
        for (int i = 0; i < N; i++) {
            int sumaFila = 0;
            for (int j = 0; j < N; j++) {
                sumaFila += arreglo[i][j];
            }
            if (sumaFila != sumaObjetivo) {
                esMagica = false;
                break;
            }
        }
        if (esMagica) {
            for (int j = 0; j < N; j++) {
                int sumaCol = 0;
                for (int i = 0; i < N; i++) {
                    sumaCol += arreglo[i][j];
                }
                if (sumaCol != sumaObjetivo) {
                    esMagica = false;
                    break;
                }
            }
        }
        if (esMagica) {
            int sumaDiag1 = 0;
            for (int i = 0; i < N; i++) {
                sumaDiag1 += arreglo[i][i];
            }
            if (sumaDiag1 != sumaObjetivo) {
                esMagica = false;
            }
        }
        if (esMagica) {
            int sumaDiag2 = 0;
            for (int i = 0; i < N; i++) {
                sumaDiag2 += arreglo[i][N - 1 - i];
            }
            if (sumaDiag2 != sumaObjetivo) {
                esMagica = false;
            }
        }
        if (esMagica) {
            System.out.println("1");
        } else {
            System.out.println("0");
        }
    }
}