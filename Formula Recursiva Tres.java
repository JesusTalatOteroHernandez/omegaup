import java.util.Scanner;

/**
 *
 * @author otero
 */

public class Main {
    
    public static int f(int x){
        if (x < 4) {
            System.out.println("1");
            return 1;
        }
        if (x > 0) {
            int nums = f(x-2) * 5;
            System.out.println(nums);
            return nums;
        }
        return 1;
    }
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);   
        int N = teclado.nextInt();
        f(N-2);
    }
}