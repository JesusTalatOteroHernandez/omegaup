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
        if (N<=20 && N>0) {
            int[] arreglo = new int[N];
            String linea = teclado.nextLine();
            String [] NUM = linea.split(" ");
            for (int i = 0; i < arreglo.length; i++) {
                arreglo[i] = Integer.parseInt(NUM[i]);
            }
            int P = teclado.nextInt();
            if (P == 1) {
                for (int i = 0; i < arreglo.length; i++) {
                    if (arreglo[i]%2!=0) {
                        System.out.print(arreglo[i] + " ");
                    }
                }
            }else if(P == 0){
                for (int i = 0; i < arreglo.length; i++) {
                    if (arreglo[i]%2==0) {
                        System.out.print(arreglo[i] + " ");
                    }
                }
            }
        }
    }
}