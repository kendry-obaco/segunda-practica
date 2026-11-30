/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][5];
        int numeroIngresado;

        for (int fila = 0; fila < 3; fila++) {
            for (int col = 0; col < 5; col++) {
                System.out.print("Ingrese el valor para fila " + fila + ", columna " + col + ": ");
                numeroIngresado = sc.nextInt();
                matriz[fila][col] = numeroIngresado + (fila * col);
            }
        }

        System.out.println("Matriz resultante:");
        for (int fila = 0; fila < 3; fila++) {
            for (int col = 0; col < 5; col++) {
                System.out.print(matriz[fila][col] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}