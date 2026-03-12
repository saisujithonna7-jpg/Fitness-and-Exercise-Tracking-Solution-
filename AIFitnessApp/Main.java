import java.util.Scanner;

/**
 * Main Class - Entry point for the AI Fitness Tracking System
 * Provides menu-driven console interface
 */
public class Main {
    private static FitnessTracker tracker;
    private static Scanner scanner;

    public static void main(String[] args) {
        tracker = new FitnessTracker();
        scanner = new Scanner(System.in);

        System.out.println("=====================================");
        System.out.println("     AI FITNESS TRACKING SYSTEM      ");
        System.out.println("=====================================\n");

        boolean running = true;
        while (running) {
            if (!tracker.isUserLoggedIn()) {
                running = displayLoginMenu();
            } else {
                running = displayMainMenu();
            }
        }

        System.out.println("\nThank you for using AI Fitness Tracking System!");
        System.out.println("Stay Fit, Stay Healthy!");
        scanner.close();
    }

    /**
     * Display login/signup menu
     * @return true to continue, false to exit
     */
    private static boolean displayLoginMenu() {
        System.out.println("\n========== LOGIN/SIGNUP MENU ==========");
        System.out.println("1. Sign Up");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.println("======================================");
        System.out.print("Enter your choice (1-3): ");

        int choice;
        try {
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            System.out.println("Invalid input! Please enter a number.");
            return true;
        }

        switch (choice) {
            case 1:
                handleSignUp();
                break;
            case 2:
                handleLogin();
                break;
            case 3:
                return false; // Exit
            default:
                System.out.println("Invalid choice! Please try again.");
        }
        return true;
    }

    /**
     * Display main menu for logged-in users
     * @return true to continue, false to exit
     */
    private static boolean displayMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add Workout");
        System.out.println("2. Calculate BMI");
        System.out.println("3. AI Suggestion");
        System.out.println("4. View Summary");
        System.out.println("5. Change Password");
        System.out.println("6. Logout");
        System.out.println("7. Exit");
        System.out.println("==============================");
        System.out.print("Enter your choice (1-7): ");

        int choice;
        try {
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            System.out.println("Invalid input! Please enter a number.");
            return true;
        }

        switch (choice) {
            case 1:
                handleAddWorkout();
                break;
            case 2:
                handleCalculateBMI();
                break;
            case 3:
                handleAISuggestion();
                break;
            case 4:
                tracker.viewSummary();
                break;
            case 5:
                handleChangePassword();
                break;
            case 6:
                tracker.logout();
                break;
            case 7:
                return false; // Exit
            default:
                System.out.println("Invalid choice! Please try again.");
        }
        return true;
    }

    /**
     * Handle user signup
     */
    private static void handleSignUp() {
        System.out.println("\n========== SIGN UP ==========");
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        System.out.print("Confirm password: ");
        String confirmPassword = scanner.nextLine().trim();

        if (!password.equals(confirmPassword)) {
            System.out.println("Passwords do not match!");
            return;
        }

        if (tracker.signUp(username, password)) {
            System.out.println("Now please login to continue.");
        }
    }

    /**
     * Handle user login
     */
    private static void handleLogin() {
        System.out.println("\n========== LOGIN ==========");
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        if (tracker.login(username, password)) {
            // Prompt for physical attributes if not set
            User user = tracker.getCurrentUser();
            if (user.getHeight() <= 0 || user.getWeight() <= 0) {
                System.out.println("\nPlease set your physical attributes:");
                System.out.print("Enter height (cm): ");
                try {
                    double height = scanner.nextDouble();
                    System.out.print("Enter weight (kg): ");
                    double weight = scanner.nextDouble();
                    scanner.nextLine(); // Consume newline
                    tracker.setUserPhysicalAttributes(height, weight);
                } catch (Exception e) {
                    scanner.nextLine(); // Clear invalid input
                    System.out.println("Invalid input!");
                }
            }
        }
    }

    /**
     * Handle add workout
     */
    private static void handleAddWorkout() {
        System.out.println("\n========== ADD WORKOUT ==========");
        System.out.print("Enter workout type (e.g., Running, Cycling, Gym, Swimming): ");
        String type = scanner.nextLine().trim();

        System.out.print("Enter duration (minutes): ");
        int duration;
        try {
            duration = scanner.nextInt();
            scanner.nextLine(); // Consume newline
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            System.out.println("Invalid input!");
            return;
        }

        System.out.print("Enter calories burned: ");
        double calories;
        try {
            calories = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            System.out.println("Invalid input!");
            return;
        }

        tracker.addWorkout(type, duration, calories);
    }

    /**
     * Handle BMI calculation
     */
    private static void handleCalculateBMI() {
        System.out.println("\n========== BMI CALCULATION ==========");

        User user = tracker.getCurrentUser();
        if (user.getHeight() <= 0 || user.getWeight() <= 0) {
            System.out.print("Enter/Update height (cm): ");
            try {
                double height = scanner.nextDouble();
                System.out.print("Enter/Update weight (kg): ");
                double weight = scanner.nextDouble();
                scanner.nextLine(); // Consume newline
                tracker.setUserPhysicalAttributes(height, weight);
            } catch (Exception e) {
                scanner.nextLine(); // Clear invalid input
                System.out.println("Invalid input!");
                return;
            }
        }

        BMI bmi = tracker.calculateBMI();
        if (bmi != null) {
            System.out.println("\n" + bmi.getBMIInfo());
            System.out.println("Category: " + bmi.getBMICategory());
        }
    }

    /**
     * Handle AI suggestion
     */
    private static void handleAISuggestion() {
        System.out.println("\n========== AI FITNESS SUGGESTION ==========");
        tracker.getAIRecommendation();
    }

    /**
     * Handle password change
     */
    private static void handleChangePassword() {
        System.out.println("\n========== CHANGE PASSWORD ==========");
        System.out.print("Enter old password: ");
        String oldPassword = scanner.nextLine().trim();

        System.out.print("Enter new password: ");
        String newPassword = scanner.nextLine().trim();

        System.out.print("Confirm new password: ");
        String confirmPassword = scanner.nextLine().trim();

        if (!newPassword.equals(confirmPassword)) {
            System.out.println("Passwords do not match!");
            return;
        }

        tracker.changePassword(oldPassword, newPassword);
    }
}
