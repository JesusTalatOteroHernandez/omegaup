import java.util.Scanner;

/**
 *
 * @author otero
 */
public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);                                        
        int[][] mapa = new int[3][3];
        
        for (int i = 0; i < mapa.length; i++) {
            String linea1 = teclado.nextLine();
            String[] COORDs = linea1.split(" ");
            for (int j = 0; j < mapa.length; j++) {
                mapa[i][j] = Integer.parseInt(COORDs[j]);
            }
        }
        
        boolean tesoroEncontrado = true;
        for (int i = 0; i < mapa.length; i++) {
            if (mapa[i][i] != mapa[i][2 - i]) {
                tesoroEncontrado = false;
            }
        }
        
        if (tesoroEncontrado) {
            System.out.println("Tesoro encontrado");
        }else{
            System.out.println("Sigue buscando");
        }
        
    }
}