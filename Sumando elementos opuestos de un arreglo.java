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
        
        if (N%2==0) {
            int[] arreglo = new int[N];
            
            String linea = teclado.nextLine();
            String[] NUMs = linea.split(" ");
            for (int i = 0; i < arreglo.length; i++) {
                arreglo[i] = Integer.parseInt(NUMs[i]);
            }
            for (int i = 0; i < N/2; i++) {
                int suma = arreglo[i] + arreglo[N - 1 - i];
                System.out.print(suma + " ");
            }
        }
    }
}