import java.util.Scanner;

public class BookSearch {

    public static void main(String[] args) {
        String[] codes = {"CS101", "JAVA1", "WEB20", "JAVA1"};
        Scanner input = new Scanner(System.in);

        System.out.print("Code: ");
        String requested = input.nextLine().trim();

        // Si está vacío, no buscamos
        if (requested.isEmpty()) {
            System.out.println("Enter a code");
        } else {
            int foundIndex = -1; // -1 significa "no encontrado"

            for (int i = 0; i < codes.length; i++) {
                // equalsIgnoreCase compara el contenido sin importar mayúsculas
                if (codes[i].equalsIgnoreCase(requested)) {
                    foundIndex = i;
                    break; // nos detenemos en la primera coincidencia
                }
            }

            // Revisamos el marcador antes de calcular la posición
            if (foundIndex == -1) {
                System.out.println("Code not found");
            } else {
                System.out.println("Shelf position: " + (foundIndex + 1));
            }
        }
    }
}