import java.io.Serializable;
import java.util.ArrayList;

/**
 * User Class - Represents a user in the AI Fitness Tracking System
 * Encapsulates user data and personal fitness information
 */
public class User implements Serializable {
    private String username;
    private String password;
    private double height; // in cm
    private double weight; // in kg
    private ArrayList<Workout> workouts;

    /**
     * Constructor to initialize a new User
     * @param username Username of the user
     * @param password Password of the user
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.height = 0;
        this.weight = 0;
        this.workouts = new ArrayList<>();
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public ArrayList<Workout> getWorkouts() {
        return workouts;
    }

    // Setters
    public void setHeight(double height) {
        if (height > 0) {
            this.height = height;
        } else {
            System.out.println("Invalid height! Please enter a positive value.");
        }
    }

    public void setWeight(double weight) {
        if (weight > 0) {
            this.weight = weight;
        } else {
            System.out.println("Invalid weight! Please enter a positive value.");
        }
    }

    /**
     * Change the user's password
     * @param oldPassword The old password for verification
     * @param newPassword The new password
     * @return true if password changed successfully, false otherwise
     */
    public boolean changePassword(String oldPassword, String newPassword) {
        if (this.password.equals(oldPassword)) {
            this.password = newPassword;
            return true;
        }
        return false;
    }

    /**
     * Add a workout to the user's workout list
     * @param workout The workout to add
     */
    public void addWorkout(Workout workout) {
        workouts.add(workout);
    }

    /**
     * Get total number of workouts
     * @return Number of workouts
     */
    public int getTotalWorkouts() {
        return workouts.size();
    }

    /**
     * Get total workout duration
     * @return Total duration in minutes
     */
    public int getTotalDuration() {
        int totalDuration = 0;
        for (Workout w : workouts) {
            totalDuration += w.getDuration();
        }
        return totalDuration;
    }

    /**
     * Get total calories burned
     * @return Total calories
     */
    public double getTotalCalories() {
        double totalCalories = 0;
        for (Workout w : workouts) {
            totalCalories += w.getCalories();
        }
        return totalCalories;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", height=" + height +
                ", weight=" + weight +
                ", totalWorkouts=" + getTotalWorkouts() +
                '}';
    }
}
