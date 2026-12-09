public class DeliveryFee {

    public static void main(String[] args) {
        // Datos fijos (cámbialos para cada prueba)
        double subtotal = 30.0;
        boolean member = true;

        // Primero revisamos si el dato es inválido
        if (subtotal < 0) {
            System.out.println("Invalid subtotal");
        } else {
            // Gratis si subtotal >= 50, o si es miembro y subtotal >= 30
            boolean freeDelivery = subtotal >= 50 || (member && subtotal >= 30);

            double fee;
            if (freeDelivery) {
                fee = 0;
            } else {
                fee = 5;
            }

            double total = subtotal + fee; // total combinado de la orden

            System.out.printf("Fee: %.2f%n", fee);
            System.out.printf("Total: %.2f%n", total);
        }
    }
}