import java.util.Scanner;

/**
 *
 * @author otero
 */
public class Main {

    public static void main(String[] args) {
        boolean mayor = true;
        Scanner teclado = new Scanner(System.in);                                        
        int N = teclado.nextInt();
        teclado.nextLine();
        
        String linea1 = teclado.nextLine();
        String[] NUMs1 = linea1.split(" ");
        int[] secuencia1 = new int[N];
        for (int i = 0; i < secuencia1.length; i++) {
            secuencia1[i] = Integer.parseInt(NUMs1[i]);
        }
        
        String linea2 = teclado.nextLine();
        String[] NUMs2 = linea2.split(" ");
        int[] secuencia2 = new int[N];
        for (int i = 0; i < secuencia2.length; i++) {
            secuencia2[i] = Integer.parseInt(NUMs2[i]);
        }
        
        for (int i = 0; i < secuencia1.length; i++) {
            if (secuencia1[i] <= secuencia2[i]) {
                mayor = false;
            }
        }
        if (mayor) {
            System.out.println("1");
        }else{
            System.out.println("0");
        }
    }
}