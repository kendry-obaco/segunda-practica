/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[12];
        int numeroIngresado;

        for (int i = 0; i < 12; i++) {
            System.out.print("Ingrese un numero positivo para la posicion " + i + ": ");
            numeroIngresado = sc.nextInt();

            if (numeroIngresado < 0) {
                System.out.println("Numero negativo no valido. Se tomara como 0.");
                numeroIngresado = 0;
            }

            numeros[i] = numeroIngresado + i;
        }

        System.out.println("Arreglo resultante:");
        for (int i = 0; i < 12; i++) {
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }

        sc.close();
    }
}