public class MinutesAnalyzer {

    // Entrada: arreglo de enteros. Devuelve el total (0 si está vacío)
    public static int sum(int[] values) {
        int total = 0;
        for (int i = 0; i < values.length; i++) {
            total += values[i];
        }
        return total;
    }

    // Devuelve cuántos valores son mayores o iguales al umbral (0 si está vacío)
    public static int countAtLeast(int[] values, int threshold) {
        int count = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i] >= threshold) {
                count++;
            }
        }
        return count;
    }

    // Devuelve el promedio decimal; lanza excepción si está vacío
    public static double average(int[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        return (double) sum(values) / values.length; // reutiliza sum
    }

    public static void main(String[] args) {
        int[] minutes = {20, 35, 15, 40, 30};
        System.out.println("Sum: " + sum(minutes));
        System.out.println("Count at least 30: " + countAtLeast(minutes, 30));
        System.out.println("Average: " + average(minutes));

        int[] small = {1, 2};
        System.out.println("Average {1, 2}: " + average(small));

        int[] empty = {};
        System.out.println("Empty sum: " + sum(empty));
        System.out.println("Empty count: " + countAtLeast(empty, 30));
        try {
            System.out.println(average(empty));
        } catch (IllegalArgumentException e) {
            System.out.println("Empty average: " + e.getMessage());
        }
    }
}