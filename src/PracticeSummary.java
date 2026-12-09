public class PracticeSummary {

    public static void main(String[] args) {
        int[] minutes = {20, 35, 15, 40, 30};

        int total = 0;
        int count = 0;            // días con al menos 30 minutos
        int max = minutes[0];     // el máximo empieza con el primer elemento
        int bestIndex = 0;        // posición del máximo

        for (int i = 0; i < minutes.length; i++) {
            total += minutes[i];          // acumulador del total
            if (minutes[i] >= 30) {
                count++;                  // contador de días que cumplen
            }
            if (minutes[i] > max) {       // > para conservar el día más temprano
                max = minutes[i];
                bestIndex = i;
            }
        }

        // (double) para que la división sea decimal
        double average = (double) total / minutes.length;

        System.out.println("Total minutes: " + total);
        System.out.println("Average per day: " + average);
        System.out.println("Days with at least 30 minutes: " + count);
        System.out.println("Largest value: " + max + " on day " + (bestIndex + 1));
    }
}