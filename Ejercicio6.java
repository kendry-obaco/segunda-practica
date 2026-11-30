/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][4];

        for (int fila = 0; fila < 3; fila++) {
            for (int col = 0; col < 4; col++) {
                System.out.print("Ingrese el valor para fila " + fila + ", columna " + col + ": ");
                matriz[fila][col] = sc.nextInt();
            }
        }

        for (int fila = 0; fila < 3; fila++) {
            for (int col = 0; col < 4; col++) {
                if (col == 0) {
                    System.out.print(matriz[fila][col]);
                } else {
                    System.out.print(" " + matriz[fila][col]);
                }
            }
            System.out.println();
        }

        sc.close();
    }
}