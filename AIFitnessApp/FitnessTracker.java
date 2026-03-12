import java.util.HashMap;
import java.util.ArrayList;

/**
 * FitnessTracker Class - Core system that manages users and their fitness data
 */
public class FitnessTracker {
    private HashMap<String, User> users;
    private User currentUser;

    /**
     * Constructor to initialize FitnessTracker
     */
    public FitnessTracker() {
        this.users = new HashMap<>();
        this.currentUser = null;
    }

    /**
     * Sign up a new user
     * @param username Username for the new user
     * @param password Password for the new user
     * @return true if signup successful, false if user already exists
     */
    public boolean signUp(String username, String password) {
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            System.out.println("Username and password cannot be empty!");
            return false;
        }

        if (users.containsKey(username)) {
            System.out.println("User already exists! Try with a different username.");
            return false;
        }

        User newUser = new User(username, password);
        users.put(username, newUser);
        System.out.println("Account created successfully for user: " + username);
        return true;
    }

    /**
     * Login a user
     * @param username Username
     * @param password Password
     * @return true if login successful, false otherwise
     */
    public boolean login(String username, String password) {
        if (username == null || password == null) {
            System.out.println("Invalid credentials!");
            return false;
        }

        if (!users.containsKey(username)) {
            System.out.println("User not found!");
            return false;
        }

        User user = users.get(username);
        if (user.getPassword().equals(password)) {
            this.currentUser = user;
            System.out.println("Login successful! Welcome, " + username);
            return true;
        } else {
            System.out.println("Incorrect password!");
            return false;
        }
    }

    /**
     * Logout the current user
     */
    public void logout() {
        if (currentUser != null) {
            System.out.println("Logged out successfully!");
            currentUser = null;
        } else {
            System.out.println("No user is currently logged in.");
        }
    }

    /**
     * Check if a user is logged in
     * @return true if user is logged in, false otherwise
     */
    public boolean isUserLoggedIn() {
        return currentUser != null;
    }

    /**
     * Get the current logged-in user
     * @return Current user object
     */
    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * Add height and weight for current user
     * @param height Height in cm
     * @param weight Weight in kg
     */
    public void setUserPhysicalAttributes(double height, double weight) {
        if (!isUserLoggedIn()) {
            System.out.println("Please login first!");
            return;
        }
        currentUser.setHeight(height);
        currentUser.setWeight(weight);
        System.out.println("Physical attributes updated successfully!");
    }

    /**
     * Add a workout for the current user
     * @param workoutType Type of workout
     * @param duration Duration in minutes
     * @param calories Calories burned
     */
    public void addWorkout(String workoutType, int duration, double calories) {
        if (!isUserLoggedIn()) {
            System.out.println("Please login first!");
            return;
        }

        if (duration <= 0 || calories < 0) {
            System.out.println("Invalid workout data!");
            return;
        }

        Workout workout = new Workout(workoutType, duration, calories);
        currentUser.addWorkout(workout);
        System.out.println("Workout added successfully!");
        System.out.println(workout);
    }

    /**
     * Calculate BMI for current user
     * @return BMI object with calculated value
     */
    public BMI calculateBMI() {
        if (!isUserLoggedIn()) {
            System.out.println("Please login first!");
            return null;
        }

        if (currentUser.getHeight() <= 0 || currentUser.getWeight() <= 0) {
            System.out.println("Please set your height and weight first!");
            return null;
        }

        BMI bmi = new BMI(currentUser.getHeight(), currentUser.getWeight());
        return bmi;
    }

    /**
     * Get AI fitness recommendations for current user
     */
    public void getAIRecommendation() {
        if (!isUserLoggedIn()) {
            System.out.println("Please login first!");
            return;
        }

        BMI bmi = calculateBMI();
        if (bmi == null) {
            return;
        }

        System.out.println("\n" + AIRecommendation.getCompleteRecommendation(bmi.getBMIValue()));
    }

    /**
     * View fitness summary for current user
     */
    public void viewSummary() {
        if (!isUserLoggedIn()) {
            System.out.println("Please login first!");
            return;
        }

        System.out.println("\n========== FITNESS SUMMARY ==========");
        System.out.println("Username: " + currentUser.getUsername());
        System.out.println("Height: " + currentUser.getHeight() + " cm");
        System.out.println("Weight: " + currentUser.getWeight() + " kg");

        BMI bmi = calculateBMI();
        if (bmi != null) {
            System.out.println("BMI: " + bmi.getBMIInfo());
        }

        System.out.println("\n--- Workout Summary ---");
        System.out.println("Total Workouts: " + currentUser.getTotalWorkouts());
        System.out.println("Total Duration: " + currentUser.getTotalDuration() + " minutes");
        System.out.println("Total Calories Burned: " + currentUser.getTotalCalories() + " kcal");

        if (currentUser.getWorkouts().size() > 0) {
            System.out.println("\n--- Workout History ---");
            int count = 1;
            for (Workout w : currentUser.getWorkouts()) {
                System.out.println(count + ". " + w);
                count++;
            }
        } else {
            System.out.println("\nNo workouts recorded yet!");
        }
        System.out.println("=====================================\n");
    }

    /**
     * Change password for current user
     * @param oldPassword Old password
     * @param newPassword New password
     * @return true if password changed successfully, false otherwise
     */
    public boolean changePassword(String oldPassword, String newPassword) {
        if (!isUserLoggedIn()) {
            System.out.println("Please login first!");
            return false;
        }

        if (currentUser.changePassword(oldPassword, newPassword)) {
            System.out.println("Password changed successfully!");
            return true;
        } else {
            System.out.println("Old password is incorrect!");
            return false;
        }
    }

    /**
     * Get total number of registered users
     * @return Number of users
     */
    public int getTotalUsers() {
        return users.size();
    }
}
