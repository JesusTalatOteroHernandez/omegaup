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
        
        int B = teclado.nextInt();
        int conteoB = 0;
        for (int i = 0; i < arreglo.length; i++) {
            if(arreglo[i] == B){
                conteoB += 1;
            }
        }
        System.out.println(conteoB);
    }
}