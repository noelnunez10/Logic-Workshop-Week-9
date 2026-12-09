public class SavingsTarget {

    public static void main(String[] args) {
        // Datos fijos (cambia target para las pruebas)
        int target = 30;
        int weeklyDeposit = 7;
        int balance = 0;
        int week = 0;

        // Seguimos ahorrando mientras todavía no lleguemos a la meta
        while (balance < target) {
            balance += weeklyDeposit; // acumulador: suma el depósito
            week++;                   // contador: cuenta las semanas
            System.out.println(week + ": " + balance);
        }

        System.out.println("Weeks needed: " + week);
    }
}