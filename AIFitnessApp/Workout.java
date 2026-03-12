import java.io.Serializable;
import java.time.LocalDate;

/**
 * Workout Class - Represents a single workout session
 */
public class Workout implements Serializable {
    private String type;
    private int duration; // in minutes
    private double calories;
    private LocalDate date;

    /**
     * Constructor to initialize a Workout
     * @param type Type of workout (e.g., "Running", "Cycling", "Gym")
     * @param duration Duration of workout in minutes
     * @param calories Calories burned during workout
     */
    public Workout(String type, int duration, double calories) {
        this.type = type;
        this.duration = duration;
        this.calories = calories;
        this.date = LocalDate.now();
    }

    // Getters
    public String getType() {
        return type;
    }

    public int getDuration() {
        return duration;
    }

    public double getCalories() {
        return calories;
    }

    public LocalDate getDate() {
        return date;
    }

    // Setters
    public void setType(String type) {
        this.type = type;
    }

    public void setDuration(int duration) {
        if (duration > 0) {
            this.duration = duration;
        } else {
            System.out.println("Invalid duration! Please enter a positive value.");
        }
    }

    public void setCalories(double calories) {
        if (calories >= 0) {
            this.calories = calories;
        } else {
            System.out.println("Invalid calories! Please enter a non-negative value.");
        }
    }

    @Override
    public String toString() {
        return "Workout{" +
                "type='" + type + '\'' +
                ", duration=" + duration + " min" +
                ", calories=" + calories +
                ", date=" + date +
                '}';
    }
}
