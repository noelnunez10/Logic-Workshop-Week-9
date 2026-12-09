import java.util.Scanner;

public class ValidatedMinutes {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean accepted = false; // bandera: empieza en false

        // Repetimos hasta que el dato sea válido
        while (!accepted) {
            System.out.print("Study minutes (1-120): ");
            String text = input.nextLine().trim();

            try {
                int minutes = Integer.parseInt(text); // puede lanzar NumberFormatException

                // La conversión funcionó, ahora validamos el rango
                if (minutes >= 1 && minutes <= 120) {
                    System.out.println("Accepted: " + minutes);
                    accepted = true; // termina el ciclo
                } else {
                    System.out.println("Use 1 through 120");
                }
            } catch (NumberFormatException ex) {
                // El texto no es un entero
                System.out.println("Enter a whole number");
            }
        }
    }
}