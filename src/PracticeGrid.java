public class PracticeGrid {

    public static void main(String[] args) {
        int[][] completed = {
                {2, 3, 1},
                {0, 4, 2},
                {3, 1, 3}
        };

        int grandTotal = 0; // fuera de los ciclos, no se reinicia

        // Total de cada estudiante (fila)
        for (int row = 0; row < completed.length; row++) {
            int rowTotal = 0; // se reinicia en cada fila
            for (int col = 0; col < completed[row].length; col++) {
                rowTotal += completed[row][col];
            }
            System.out.println("Student " + (row + 1) + ": " + rowTotal);
            grandTotal += rowTotal;
        }

        // Total de cada día (columna): el ciclo externo recorre columnas
        for (int col = 0; col < completed[0].length; col++) {
            int colTotal = 0; // se reinicia en cada columna
            for (int row = 0; row < completed.length; row++) {
                colTotal += completed[row][col];
            }
            System.out.println("Day " + (col + 1) + ": " + colTotal);
        }

        // Cantidad de celdas calculada con las dimensiones, no escrita como 9
        int cells = completed.length * completed[0].length;
        double average = (double) grandTotal / cells;

        System.out.println("Grand total: " + grandTotal);
        System.out.printf("Average per cell: %.2f%n", average);
    }
}