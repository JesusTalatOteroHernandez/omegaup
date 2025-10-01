import java.util.Scanner;

/**
 *
 * @author otero
 */

public class Main {
   
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String cadena = teclado.nextLine();

        char[] caracteres = cadena.toCharArray();

        for (int i = 0; i < caracteres.length - 1; i++) {
            for (int j = 0; j < caracteres.length - i - 1; j++) {
                if (caracteres[j] > caracteres[j + 1]) {
                    char temp = caracteres[j];
                    caracteres[j] = caracteres[j + 1];
                    caracteres[j + 1] = temp;
                }
            }
        }

        int i = 0;
        while (i < caracteres.length) {
            char actual = caracteres[i];
            int contador = 1;

            int j = i + 1;
            while (j < caracteres.length && caracteres[j] == actual) {
                contador++;
                j++;
            }

            System.out.print(contador + "" + actual);

            i = j;
        }

    }
}