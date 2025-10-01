import java.util.Scanner;

/**
 *
 * @author otero
 */
public class Main {

    public static int f(int x){
        if (x <= 5) {
            return 1;
        }
        if (x > 0) {
            return f(x-2)*5;
        }
        return 1;
    }
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);   
        int N = teclado.nextInt();
        System.out.println(f(N));
    }
}