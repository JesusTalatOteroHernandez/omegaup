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
        teclado.nextLine();
        int[] original = new int[N];
        
        String linea = teclado.nextLine();
        String[] NUMs = linea.split(" ");
        
        for (int i = 0; i < N; i++) {
            original[i] = Integer.parseInt(NUMs[i]);
        }
        
        int[] copia = original.clone();
        Arrays.sort(copia);
        
        int mediana = copia[N / 2];
        int indice = -1;
        
        for (int i = 0; i < N; i++) {
            if (original[i] == mediana) {
                indice = i;
                break;
            }
        }
        
        System.out.println(mediana + " " + indice);

    }
}