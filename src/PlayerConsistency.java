import java.util.Scanner;

public class PlayerConsistency {

    // Total de los valores del arreglo (del ejercicio 10)
    public static int sum(int[] values) {
        int total = 0;
        for (int i = 0; i < values.length; i++) {
            total += values[i];
        }
        return total;
    }

    // Promedio decimal, reutiliza sum (del ejercicio 10)
    public static double average(int[] values) {
        return (double) sum(values) / values.length;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] scores = new int[7];

        // 1. Entrada: guardamos los 7 puntajes
        for (int i = 0; i < scores.length; i++) {
            System.out.print("Game " + (i + 1) + " points: ");
            scores[i] = input.nextInt();
        }

        // 2. Cálculo: el promedio completo, sin redondear
        double avg = average(scores);
        System.out.printf("Average: %.2f%n", avg);

        // 3. Segunda pasada: juegos estrictamente por encima del promedio
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] > avg) {
                System.out.println("Game " + (i + 1) + ": " + scores[i]);
                count++;
            }
        }

        // 4. Reporte
        if (count == 0) {
            System.out.println("No games above average");
        }
        if (count >= 4) {
            System.out.println("Consistent performance");
        } else {
            System.out.println("Needs more consistency");
        }
    }
}