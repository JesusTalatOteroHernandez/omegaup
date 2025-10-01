import java.util.Scanner;

/**
 *
 * @author otero
 */

public class Main {
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);   
        
        char[][] gato = new char[3][3];
        for (int i = 0; i < gato.length; i++) {
            String linea = teclado.nextLine();
            for (int j = 0; j < gato.length; j++) {
                gato[i][j] = linea.charAt(j);
            }
        }
         String resultado = "Bailo Verta :S";

        for (int i = 0; i < 3; i++) {
            if (gato[i][0] == gato[i][1] && gato[i][1] == gato[i][2]) {
                if (gato[i][0] == 'x') {
                    resultado = "Roots!:D";
                } else if (gato[i][0] == 'o') {
                    resultado = "Velafloow 8)";
                }
            }
        }

        for (int j = 0; j < 3; j++) {
            if (gato[0][j] == gato[1][j] && gato[1][j] == gato[2][j]) {
                if (gato[0][j] == 'x') {
                    resultado = "Roots!:D";
                } else if (gato[0][j] == 'o') {
                    resultado = "Velafloow 8)";
                }
            }
        }

        if (gato[0][0] == gato[1][1] && gato[1][1] == gato[2][2]) {
            if (gato[0][0] == 'x') {
                resultado = "Roots!:D";
            } else if (gato[0][0] == 'o') {
                resultado = "Velafloow 8)";
            }
        }
        if (gato[0][2] == gato[1][1] && gato[1][1] == gato[2][0]) {
            if (gato[0][2] == 'x') {
                resultado = "Roots!:D";
            } else if (gato[0][2] == 'o') {
                resultado = "Velafloow 8)";
            }
        }

        System.out.println(resultado);
    }
}