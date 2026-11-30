/**
 * @author Kendry Mathias Obaco Romero
 */
import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] numeros = new double[10];
        String textoNumero;
        double sumaTotal = 0;
        double promedio;

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el numero real " + (i + 1) + ": ");
            textoNumero = sc.nextLine().replace(",", ".");
            numeros[i] = Double.parseDouble(textoNumero);
            sumaTotal += numeros[i];
        }

        promedio = sumaTotal / 10;

        System.out.println("Suma total: " + sumaTotal);
        System.out.println("Promedio: " + promedio);

        sc.close();
    }
}