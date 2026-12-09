public class StudyTrackerDemo {

    public static void main(String[] args) {
        // Dos objetos independientes
        StudyTracker ana = new StudyTracker("Ana");
        StudyTracker ben = new StudyTracker("Ben");

        // Sesiones de Ana
        System.out.println("Ana adds 25: " + ana.addSession(25));
        System.out.println("Ana adds 35: " + ana.addSession(35));
        System.out.println("Ana adds -5: " + ana.addSession(-5));

        // Sesión de Ben
        System.out.println("Ben adds 20: " + ben.addSession(20));

        // Totales y meta de 60
        System.out.println(ana.getName() + " total: " + ana.getTotalMinutes());
        System.out.println(ben.getName() + " total: " + ben.getTotalMinutes());
        System.out.println(ana.getName() + " reached goal of 60: " + ana.hasReachedGoal(60));
        System.out.println(ben.getName() + " reached goal of 60: " + ben.hasReachedGoal(60));

        // Pruebas con 0 y 121: el total de Ana debe seguir en 60
        System.out.println("Ana adds 0: " + ana.addSession(0));
        System.out.println("Ana adds 121: " + ana.addSession(121));
        System.out.println(ana.getName() + " total: " + ana.getTotalMinutes());
    }
}