import java.util.Scanner;

public class StudyProfile {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Study minutes: ");
        int minutes = input.nextInt();
        input.nextLine(); // consume el salto de línea que queda después del número

        System.out.print("Full name: ");
        String name = input.nextLine().trim(); // trim quita los espacios de los lados

        // Validamos antes de usar charAt(0)
        if (name.isEmpty()) {
            System.out.println("Invalid name");
        } else {
            System.out.println("Name: " + name);
            System.out.println("Uppercase: " + name.toUpperCase());
            System.out.println("First character: " + name.charAt(0));
            System.out.println("Planned minutes: " + minutes);
        }
    }
}