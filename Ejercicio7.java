/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[4][4];
        int sumaTotal = 0;

        for (int fila = 0; fila < 4; fila++) {
            for (int col = 0; col < 4; col++) {
                System.out.print("Ingrese el valor para fila " + fila + ", columna " + col + ": ");
                matriz[fila][col] = sc.nextInt();
                sumaTotal += matriz[fila][col];
            }
        }

        System.out.println("Suma total de todos los elementos: " + sumaTotal);

        sc.close();
    }
}