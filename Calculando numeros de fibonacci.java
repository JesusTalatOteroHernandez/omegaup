import java.util.Scanner;

/**
 *
 * @author otero
 */

public class Main {
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        long n = teclado.nextLong();
        
        // El periodo para módulo 2017 es 2017*8 = 16136
        long periodo = 16136;
        long n_reducido = n % periodo;
        
        long a = 1, b = 1, c = 1;
        
        for (long i = 3; i <= n_reducido; i++) {
            c = (a + b) % 2017;
            a = b;
            b = c;
        }
        
        if (n == 1 || n == 2) {
            System.out.println(1);
        } else {
            System.out.println(c);
        }
    }
}