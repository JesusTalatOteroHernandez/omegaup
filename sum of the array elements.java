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
        int[] array =new int[N];
        
        String linea = teclado.nextLine();
        String[] NUMs = linea.split(" ");
        for (int i = 0; i < array.length; i++) {
            array[i] = Integer.parseInt(NUMs[i]);
        }
        int suma = 0;
        for (int i = 0; i < array.length; i++) {
            suma += array[i];
        }
        System.out.println(suma);
    }
}