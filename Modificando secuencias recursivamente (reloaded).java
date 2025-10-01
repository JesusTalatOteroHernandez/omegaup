import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author otero
 */

public class Main {
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int N = teclado.nextInt();
        int[] secuencia = new int[N];

        for (int i = 0; i < N; i++) {
            secuencia[i] = teclado.nextInt();
        }

        f(secuencia, 0, N - 1);
        for (int i = 0; i < N; i++) {
            System.out.print(secuencia[i]);
            if (i < N - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
        
    }
    
    public static void f(int[] secuencia, int inicio, int fin) {
        int n = fin - inicio + 1;
        
        if (n < 2) {
            return;
        }

        if (secuencia[inicio] % 2 == 0) {
            int[] temp = new int[n - 1];
            for (int i = 0; i < n - 1; i++) {
                temp[i] = secuencia[inicio + i];
            }
            Arrays.sort(temp);
            for (int i = 0; i < n - 1; i++) {
                secuencia[inicio + i] = temp[i];
            }
            
            f(secuencia, inicio, fin - 1);
        }
        
        if (secuencia[fin] % 2 == 0) {
            int izquierda = inicio + 1;
            int derecha = fin;
            while (izquierda < derecha) {
                int temp = secuencia[izquierda];
                secuencia[izquierda] = secuencia[derecha];
                secuencia[derecha] = temp;
                izquierda++;
                derecha--;
            }
            
            f(secuencia, inicio + 1, fin);
        }
    }
}