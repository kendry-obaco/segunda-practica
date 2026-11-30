/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[4][4];
        int sumaDiagonal = 0;

        for (int fila = 0; fila < 4; fila++) {
            for (int col = 0; col < 4; col++) {
                System.out.print("Ingrese el valor para fila " + fila + ", columna " + col + ": ");
                matriz[fila][col] = sc.nextInt();
            }
        }

        System.out.println("Elementos de la diagonal principal:");
        for (int fila = 0; fila < 4; fila++) {
            for (int col = 0; col < 4; col++) {
                if (fila == col) {
                    System.out.println(matriz[fila][col]);
                    sumaDiagonal += matriz[fila][col];
                }
            }
        }

        System.out.println("Suma de la diagonal principal: " + sumaDiagonal);

        sc.close();
    }
}