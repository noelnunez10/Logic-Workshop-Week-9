public class SessionPlanner {

    public static void main(String[] args) {
        // Datos fijos
        int totalMinutes = 135;
        final int BLOCK_MINUTES = 25; // constante, no se puede cambiar

        // División entera: bloques completos
        int blocks = totalMinutes / BLOCK_MINUTES;
        // Residuo: minutos que sobran
        int leftover = totalMinutes % BLOCK_MINUTES;
        // 60.0 para que la división sea decimal
        double hours = totalMinutes / 60.0;

        // Reporte con etiquetas
        System.out.println("Total minutes: " + totalMinutes);
        System.out.println("Complete blocks: " + blocks);
        System.out.println("Leftover minutes: " + leftover);
        System.out.printf("Duration: %.2f hours%n", hours);
    }
}