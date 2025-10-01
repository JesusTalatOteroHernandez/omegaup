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
        int[] arreglo = new int[N];
        
        String linea = teclado.nextLine();
        String[] NUMs = linea.split(" ");
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = Integer.parseInt(NUMs[i]);
        }
        
        int maximo = 0;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] > maximo) {
                maximo = arreglo[i];
            }

        }
        int minimos = 0;
        int[] nuevoArreglo = new int[N];
        
        for (int i = 0; i < nuevoArreglo.length; i++) {
            if (maximo != arreglo[i]) {
                nuevoArreglo[i] = arreglo[i];
                minimos ++;
            }
            
        }
        System.out.println(minimos);
        for (int i = 0; i < arreglo.length; i++) {
            if (nuevoArreglo[i] != 0) {
                System.out.print(nuevoArreglo[i] + " ");
            }
        }
    }
}