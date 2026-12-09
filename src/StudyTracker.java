public class StudyTracker {
    private String name;
    private int totalMinutes;

    // Constructor: guarda el nombre sin espacios y empieza el total en cero
    public StudyTracker(String name) {
        this.name = name.trim();
        this.totalMinutes = 0;
    }

    // Acepta solo de 1 a 120 minutos; si no, no cambia el total
    public boolean addSession(int minutes) {
        if (minutes >= 1 && minutes <= 120) {
            totalMinutes += minutes;
            return true;
        }
        return false;
    }

    public String getName() {
        return name;
    }

    public int getTotalMinutes() {
        return totalMinutes;
    }

    // true si el total llegó a la meta o la pasó
    public boolean hasReachedGoal(int goal) {
        return totalMinutes >= goal;
    }
}