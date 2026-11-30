/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el numero entero para la posicion " + i + ": ");
            numeros[i] = sc.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            System.out.println("Posicion " + i + ":" + numeros[i]);
        }

        sc.close();
    }
}
