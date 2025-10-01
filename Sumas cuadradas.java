import java.util.Scanner;

/**
 *
 * @author otero
 */
public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);   
         int N = teclado.nextInt();
        int K = teclado.nextInt();
        
        int maxNum = 1;
        while (maxNum * maxNum <= N) {
            maxNum++;
        }
        maxNum--; 
        
        int[][][] formas = new int[N + 1][K + 1][maxNum + 2];
        
        for (int i = 0; i <= maxNum + 1; i++) {
            formas[0][0][i] = 1;
        }
        
        for (int num = maxNum; num >= 1; num--) {
            int cuadrado = num * num;
            for (int suma = 0; suma <= N; suma++) {
                for (int k = 0; k <= K; k++) {
                    formas[suma][k][num] = formas[suma][k][num + 1];
                    
                    if (suma >= cuadrado && k >= 1) {
                        formas[suma][k][num] += formas[suma - cuadrado][k - 1][num];
                    }
                }
            }
        }
        System.out.println(formas[N][K][1]);
    }
}