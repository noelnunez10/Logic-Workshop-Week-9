import java.util.Scanner;

public class StudyMenu {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        // do/while: el menú se muestra al menos una vez
        do {
            System.out.println("1 Focus | 2 Break | 0 Exit");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Focus session: 25 minutes");
                    break; // sale del switch, no del ciclo
                case 2:
                    System.out.println("Short break: 5 minutes");
                    break;
                case 0:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Unknown option");
            }
        } while (choice != 0); // esta condición decide si el ciclo se repite
    }
}