import java.util.Scanner;

/**
 *
 * @author otero
 */
public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);   
        int[][] matriz = new int[3][3];
        
        for (int i = 0; i < matriz.length; i++) {
            String linea = teclado.nextLine();
            String[] NUMs = linea.split(" ");
            for (int j = 0; j < matriz.length; j++) {
                matriz[i][j] = Integer.parseInt(NUMs[j]);
            }
        }
        boolean magicFilas = true;
        
        for (int i = 0; i < matriz.length; i++) {
            int sumaFilas = 0;
            for (int j = 0; j < matriz.length; j++) {
                sumaFilas += matriz[i][j]; 
                if (sumaFilas != 15) {
                    magicFilas = false;
                }else{
                    magicFilas = true;
                }
            }
        }
        if (magicFilas) {
            for (int j = 0; j < 3; j++) {
                int sumaCol = 0;
                for (int i = 0; i < 3; i++) {
                    sumaCol += matriz[i][j];
                }
                if (sumaCol != 15) {
                    magicFilas = false;
                }else{
                    magicFilas = true;
                }
            }
        }
        
        if (magicFilas) {
            int sumaDiag1 = matriz[0][0] + matriz[1][1] + matriz[2][2];
            int sumaDiag2 = matriz[0][2] + matriz[1][1] + matriz[2][0];
            if (sumaDiag1 != 15 || sumaDiag2 != 15) {
                magicFilas = false;
            }else{
                magicFilas = true;
            }
        }

        if (magicFilas) {
            System.out.println("SI");
        } else {
            System.out.println("NO");
        }
    }
}