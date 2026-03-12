/**
 * AIRecommendation Class - Provides AI-based fitness suggestions based on BMI
 */
public class AIRecommendation {

    /**
     * Get workout recommendations based on BMI
     * @param bmiValue The BMI value
     * @return Personalized workout recommendations
     */
    public static String getWorkoutRecommendation(double bmiValue) {
        if (bmiValue > 25) {
            return getWeightLossExercises();
        } else if (bmiValue < 18.5) {
            return getMuscleGainExercises();
        } else {
            return getMaintenanceExercises();
        }
    }

    /**
     * Get diet recommendations based on BMI
     * @param bmiValue The BMI value
     * @return Personalized diet recommendations
     */
    public static String getDietRecommendation(double bmiValue) {
        if (bmiValue > 25) {
            return getWeightLossDiet();
        } else if (bmiValue < 18.5) {
            return getMuscleGainDiet();
        } else {
            return getMaintenanceDiet();
        }
    }

    /**
     * Get weight loss exercises
     * @return Weight loss exercise recommendations
     */
    private static String getWeightLossExercises() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== AI RECOMMENDATION: WEIGHT LOSS EXERCISES ===\n");
        sb.append("Your BMI indicates Overweight/Obese category.\n\n");
        sb.append("RECOMMENDED EXERCISES:\n");
        sb.append("1. Cardio Workouts:\n");
        sb.append("   - Running: 30-45 minutes, 5 times per week\n");
        sb.append("   - Cycling: 45-60 minutes, 4 times per week\n");
        sb.append("   - Swimming: 40-50 minutes, 4 times per week\n\n");
        sb.append("2. High-Intensity Interval Training (HIIT):\n");
        sb.append("   - 20-30 minutes sessions, 3 times per week\n");
        sb.append("   - Alternate between high and low intensity\n\n");
        sb.append("3. Light Strength Training:\n");
        sb.append("   - Focus on compound movements\n");
        sb.append("   - 2-3 times per week, 20-30 minutes\n\n");
        sb.append("4. Daily Activities:\n");
        sb.append("   - Walking: At least 30 minutes daily\n");
        sb.append("   - Take stairs instead of elevators\n");
        sb.append("   - Reduce sitting time\n");
        return sb.toString();
    }

    /**
     * Get muscle gain exercises
     * @return Muscle gain exercise recommendations
     */
    private static String getMuscleGainExercises() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== AI RECOMMENDATION: MUSCLE GAIN EXERCISES ===\n");
        sb.append("Your BMI indicates Underweight category.\n\n");
        sb.append("RECOMMENDED EXERCISES:\n");
        sb.append("1. Strength Training:\n");
        sb.append("   - Push-ups, Pull-ups, Squats: 3 sets, 10-12 reps\n");
        sb.append("   - Deadlifts, Bench Press: 3 sets, 8-10 reps\n");
        sb.append("   - 4-5 times per week\n\n");
        sb.append("2. Resistance Training:\n");
        sb.append("   - Use dumbbells or weight machines\n");
        sb.append("   - Progressive increase in weight\n");
        sb.append("   - 3 sets per exercise\n\n");
        sb.append("3. Cardio (Light):\n");
        sb.append("   - 20-30 minutes, 2 times per week\n");
        sb.append("   - Walking or light jogging\n\n");
        sb.append("4. Rest Days:\n");
        sb.append("   - 2-3 rest days per week for muscle recovery\n");
        sb.append("   - Proper sleep (8+ hours daily)\n");
        return sb.toString();
    }

    /**
     * Get maintenance exercises
     * @return Maintenance exercise recommendations
     */
    private static String getMaintenanceExercises() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== AI RECOMMENDATION: MAINTENANCE EXERCISES ===\n");
        sb.append("Your BMI is in the healthy range.\n\n");
        sb.append("RECOMMENDED EXERCISES:\n");
        sb.append("1. Mixed Cardio:\n");
        sb.append("   - 150 minutes per week (moderate intensity)\n");
        sb.append("   - Running, cycling, swimming, brisk walking\n\n");
        sb.append("2. Strength Training:\n");
        sb.append("   - 2-3 times per week\n");
        sb.append("   - All major muscle groups\n");
        sb.append("   - 2-3 sets per exercise\n\n");
        sb.append("3. Flexibility Work:\n");
        sb.append("   - Yoga or stretching: 2-3 times per week\n");
        sb.append("   - 15-20 minutes per session\n\n");
        sb.append("4. Daily Activity:\n");
        sb.append("   - Maintain consistent exercise routine\n");
        sb.append("   - Stay active throughout the day\n");
        return sb.toString();
    }

    /**
     * Get weight loss diet recommendations
     * @return Weight loss diet suggestions
     */
    private static String getWeightLossDiet() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== AI DIET RECOMMENDATION: WEIGHT LOSS ==\n");
        sb.append("1. Calorie Intake: 1800-2200 kcal per day\n");
        sb.append("2. Protein: 25-30% of daily calories\n");
        sb.append("3. Include: Lean meats, fruits, vegetables, whole grains\n");
        sb.append("4. Avoid: Sugary drinks, processed foods, excess oil\n");
        return sb.toString();
    }

    /**
     * Get muscle gain diet recommendations
     * @return Muscle gain diet suggestions
     */
    private static String getMuscleGainDiet() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== AI DIET RECOMMENDATION: MUSCLE GAIN ===\n");
        sb.append("1. Calorie Intake: 2500-3000 kcal per day\n");
        sb.append("2. Protein: 30-35% of daily calories\n");
        sb.append("3. Include: Eggs, chicken, fish, dairy, nuts\n");
        sb.append("4. Timing: Protein within 2 hours post-workout\n");
        return sb.toString();
    }

    /**
     * Get maintenance diet recommendations
     * @return Maintenance diet suggestions
     */
    private static String getMaintenanceDiet() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n=== AI DIET RECOMMENDATION: MAINTENANCE ===\n");
        sb.append("1. Calorie Intake: 2000-2400 kcal per day\n");
        sb.append("2. Protein: 20-25% of daily calories\n");
        sb.append("3. Balanced diet with carbs, proteins, and fats\n");
        sb.append("4. Eat healthy snacks and stay hydrated\n");
        return sb.toString();
    }

    /**
     * Get complete AI recommendation (workout + diet)
     * @param bmiValue The BMI value
     * @return Complete recommendation
     */
    public static String getCompleteRecommendation(double bmiValue) {
        return getWorkoutRecommendation(bmiValue) + getDietRecommendation(bmiValue);
    }
}
