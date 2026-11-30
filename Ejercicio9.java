/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[5][5];
        int mayor = 0;
        int menor = 0;

        for (int fila = 0; fila < 5; fila++) {
            for (int col = 0; col < 5; col++) {
                System.out.print("Ingrese el valor para fila " + fila + ", columna " + col + ": ");
                matriz[fila][col] = sc.nextInt();
            }
        }

        mayor = matriz[0][0];
        menor = matriz[0][0];

        for (int fila = 0; fila < 5; fila++) {
            for (int col = 0; col < 5; col++) {
                if (matriz[fila][col] > mayor) {
                    mayor = matriz[fila][col];
                }
                if (matriz[fila][col] < menor) {
                    menor = matriz[fila][col];
                }
            }
        }

        System.out.println("Mayor valor: " + mayor);
        System.out.println("Menor valor: " + menor);

        sc.close();
    }
}