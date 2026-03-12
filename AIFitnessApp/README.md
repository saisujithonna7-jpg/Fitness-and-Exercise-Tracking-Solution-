# AI Fitness Tracking System - Java Console Application

## Overview
This is a complete Java console application that converts the AI Fitness Tracking System from HTML/JavaScript to a proper Data Structures and OOP-based implementation.

## Project Structure

### Files in AIFitnessApp folder:
1. **User.java** - Represents a user account
   - Properties: username, password, height, weight, workouts
   - Methods: login, changePassword, addWorkout, calculate totals

2. **Workout.java** - Represents a single workout session
   - Properties: type, duration (minutes), calories, date
   - Methods: getters/setters for workout details

3. **BMI.java** - Calculates and manages BMI
   - Formula: BMI = weight (kg) / (height (m))²
   - Methods: calculateBMI(), getBMICategory(), isWeightLossNeeded()

4. **AIRecommendation.java** - Provides AI-based fitness suggestions
   - Methods: getWorkoutRecommendation(), getDietRecommendation()
   - Suggests exercises based on BMI category

5. **FitnessTracker.java** - Core system manager
   - Uses HashMap<String, User> for storing users
   - Uses ArrayList<Workout> for storing workouts per user
   - Methods: signUp(), login(), addWorkout(), calculateBMI(), etc.

6. **Main.java** - Entry point with menu-driven interface
   - 7 menu options
   - Handles user input and navigation

## Features Implemented

### 1. User Authentication
- **Sign Up**: Create new user account
- **Login**: Authenticate user
- **Change Password**: Update password with verification

### 2. Workout Management
- **Add Workout**: Record workout type, duration, calories
- **Workout Tracking**: Store all workouts in ArrayList
- Uses ArrayList traversal for summary calculations

### 3. BMI Calculation
- Input height (cm) and weight (kg)
- Automatic BMI calculation
- BMI Categories: Underweight, Normal, Overweight, Obese

### 4. AI Fitness Suggestions
- **BMI > 25**: Weight loss exercises (Cardio, HIIT, Strength Training)
- **BMI < 18.5**: Muscle gain exercises (Strength Training, Resistance)
- **BMI 18.5-25**: Maintenance exercises (Mixed Cardio, Flexibility)
- Includes diet recommendations

### 5. Summary & Statistics
- Total number of workouts
- Total duration (minutes)
- Total calories burned
- Workout history with details
- Current BMI and category

### 6. Menu-Driven Program
```
1. Sign Up
2. Login
3. Add Workout
4. Calculate BMI
5. AI Suggestion
6. View Summary
7. Change Password
8. Logout/Exit
```

## OOP Principles Used

### Encapsulation
- Private instance variables with getter/setter methods
- Data validation in setter methods

### Inheritance
- Implements Serializable interface for future file I/O

### Polymorphism
- Method overriding and overloading
- Static methods for AI recommendations

### Abstraction
- Complex BMI calculations hidden in BMI class
- AI recommendation logic encapsulated in AIRecommendation class

### Classes and Objects
- Each class has specific responsibility
- Objects created and managed appropriately

## Data Structures Used

1. **HashMap<String, User>**
   - Fast user lookup by username
   - O(1) average time complexity

2. **ArrayList<Workout>**
   - Dynamic array for flexible workout storage
   - O(1) append time
   - O(n) for traversal (used in summary calculations)

## How to Compile and Run

### Using Command Line:

1. Navigate to the AIFitnessApp folder:
```bash
cd c:\Users\saisu\OneDrive\Desktop\FWD\AIFitnessApp
```

2. Compile all Java files:
```bash
javac *.java
```

3. Run the application:
```bash
java Main
```

### Using IDE (Eclipse, IntelliJ, VS Code):
1. Create a new Java project
2. Add all Java files to src folder
3. Run Main.java

## Sample Usage

1. **First Run**: Sign up with username and password
2. **Login**: Use created credentials
3. **Set Physical Attributes**: Enter height and weight
4. **Add Workouts**: Add multiple workout records
5. **Calculate BMI**: View your BMI and category
6. **Get AI Suggestions**: Receive personalized recommendations
7. **View Summary**: See all your fitness statistics

## Example Scenario

```
User: john_doe
Password: fitness123
Height: 175 cm
Weight: 85 kg

BMI Calculation: 85 / (1.75 * 1.75) = 27.76 (Overweight)

AI Recommendation: Weight Loss Exercises
- Running 30-45 minutes
- HIIT 3 times weekly
- Light strength training
- Diet: 1800-2200 kcal with 25-30% protein
```

## Code Quality

- Clean, readable code with comments
- Proper naming conventions (CamelCase)
- Input validation and error handling
- User-friendly console interface
- Modular design for easy maintenance

## Future Enhancements

1. File I/O for persistent data storage
2. Database integration
3. GUI using Swing/JavaFX
4. Advanced statistics and analysis
5. Social features (friend tracking)
6. Mobile app integration

## Author Notes

This project demonstrates:
- Proper OOP design patterns
- Effective use of Data Structures
- Clean code principles
- User interface design
- System architecture for medium-scale applications

Perfect for learning DSA and OOP concepts in Java!
