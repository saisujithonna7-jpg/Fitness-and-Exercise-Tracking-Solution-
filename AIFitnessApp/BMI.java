/**
 * BMI Class - Calculates and manages BMI (Body Mass Index)
 * BMI = weight (kg) / (height (m))^2
 */
public class BMI {
    private double height; // in cm
    private double weight; // in kg
    private double bmiValue;

    /**
     * Constructor to initialize BMI calculator
     * @param height Height in cm
     * @param weight Weight in kg
     */
    public BMI(double height, double weight) {
        this.height = height;
        this.weight = weight;
        calculateBMI();
    }

    /**
     * Calculate BMI value
     */
    private void calculateBMI() {
        if (height <= 0 || weight <= 0) {
            System.out.println("Invalid height or weight!");
            this.bmiValue = 0;
            return;
        }
        // Convert height from cm to meters
        double heightInMeters = height / 100;
        this.bmiValue = weight / (heightInMeters * heightInMeters);
    }

    /**
     * Get the calculated BMI value
     * @return BMI value
     */
    public double getBMIValue() {
        return bmiValue;
    }

    /**
     * Get BMI category based on value
     * @return Category (Underweight, Normal, Overweight, Obese)
     */
    public String getBMICategory() {
        if (bmiValue < 18.5) {
            return "Underweight";
        } else if (bmiValue < 25) {
            return "Normal Weight";
        } else if (bmiValue < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    /**
     * Get detailed BMI information
     * @return String containing BMI value and category
     */
    public String getBMIInfo() {
        return String.format("BMI: %.2f (%s)", bmiValue, getBMICategory());
    }

    /**
     * Determine if weight loss is needed
     * @return true if BMI > 25, false otherwise
     */
    public boolean isWeightLossNeeded() {
        return bmiValue > 25;
    }

    /**
     * Determine if muscle gain is needed
     * @return true if BMI < 18.5, false otherwise
     */
    public boolean isMuscleGainNeeded() {
        return bmiValue < 18.5;
    }

    /**
     * Determine if maintenance workouts are suitable
     * @return true if BMI between 18.5 and 25
     */
    public boolean isMaintenanceNeeded() {
        return bmiValue >= 18.5 && bmiValue < 25;
    }

    @Override
    public String toString() {
        return getBMIInfo();
    }
}
