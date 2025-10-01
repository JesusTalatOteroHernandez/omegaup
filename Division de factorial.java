import java.util.Scanner;

/**
 *
 * @author otero
 */

public class Main {
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String linea = teclado.nextLine();
        String[] NUMs = linea.split(" ");
        int a = Integer.parseInt(NUMs[0]);
        int b = Integer.parseInt(NUMs[1]);

        int[] numeros = new int[a];   
        for (int i = 0; i < a; i++) {
            numeros[i] = i + 1;       
        }

        long resultado = 1;
        for (int i = b; i < a; i++) { 
            resultado *= numeros[i];
        }

        System.out.println(resultado);
    }
}