# AI Fitness Tracking System - Quick Start Guide

## How to Run the Application

### Step 1: Open Command Prompt
Navigate to the AIFitnessApp folder and run:
```bash
cd c:\Users\saisu\OneDrive\Desktop\FWD\AIFitnessApp
java Main
```

### Step 2: Menu Options

#### Before Login:
1. **Sign Up** - Create your account with username and password
2. **Login** - Login with existing credentials
3. **Exit** - Close the application

#### After Login (Main Menu):
1. **Add Workout** - Record a new workout session
2. **Calculate BMI** - Calculate and view your BMI
3. **AI Suggestion** - Get personalized fitness recommendations
4. **View Summary** - See all your fitness statistics
5. **Change Password** - Update your password
6. **Logout** - Log out from your account
7. **Exit** - Close the application

## Class Overview

### 1. User.java
```
Attributes:
- username (String)
- password (String)
- height (double) - in cm
- weight (double) - in kg
- workouts (ArrayList<Workout>)

Methods:
- changePassword(oldPassword, newPassword)
- addWorkout(workout)
- getTotalWorkouts()
- getTotalDuration()
- getTotalCalories()
```

### 2. Workout.java
```
Attributes:
- type (String)
- duration (int) - in minutes
- calories (double)
- date (LocalDate)

Methods:
- Getters and setters for all attributes
```

### 3. BMI.java
```
Attributes:
- height (double)
- weight (double)
- bmiValue (double)

Methods:
- calculateBMI()
- getBMIValue()
- getBMICategory() - Returns: Underweight, Normal, Overweight, Obese
- isWeightLossNeeded()
- isMuscleGainNeeded()
- isMaintenanceNeeded()
```

### 4. AIRecommendation.java
```
Static Methods:
- getWorkoutRecommendation(bmiValue)
- getDietRecommendation(bmiValue)
- getCompleteRecommendation(bmiValue)

AI Logic:
- BMI > 25: Weight loss exercises + diet
- BMI < 18.5: Muscle gain exercises + diet
- BMI 18.5-25: Maintenance exercises + diet
```

### 5. FitnessTracker.java
```
Attributes:
- users (HashMap<String, User>)
- currentUser (User)

Methods:
- signUp(username, password)
- login(username, password)
- logout()
- isUserLoggedIn()
- addWorkout(type, duration, calories)
- calculateBMI()
- getAIRecommendation()
- viewSummary()
- changePassword(oldPassword, newPassword)
```

### 6. Main.java
```
Methods:
- displayLoginMenu()
- displayMainMenu()
- handleSignUp()
- handleLogin()
- handleAddWorkout()
- handleCalculateBMI()
- handleAISuggestion()
- handleChangePassword()
```

## Data Structures Used

### HashMap<String, User>
- Stores registered users with username as key
- Fast O(1) lookup for login verification
- Located in: FitnessTracker.java

### ArrayList<Workout>
- Stores workouts for each user
- Dynamic sizing as workouts are added
- Used for traversal to calculate totals
- Located in: User.java

## Sample Test Case

```
Input:
1. Sign Up
   Username: john_doe
   Password: fitness123

2. Login
   Username: john_doe
   Password: fitness123
   Height: 175 cm
   Weight: 85 kg

3. Add Workouts:
   - Running, 30 mins, 300 calories
   - Cycling, 45 mins, 400 calories
   - Gym, 60 mins, 500 calories

4. Calculate BMI
   Output: BMI: 27.76 (Overweight)

5. AI Suggestion
   Output: Weight loss exercises recommended

6. View Summary
   Output: Total 3 workouts, 135 minutes, 1200 calories

7. Change Password
```

## Features Highlighted

✅ **Object-Oriented Design**
- Proper encapsulation with private variables
- Getter/setter methods
- Clear class responsibilities

✅ **Data Structures**
- HashMap for O(1) user lookup
- ArrayList for dynamic workout storage

✅ **AI Intelligence**
- BMI-based recommendations
- Personalized workout suggestions
- Diet recommendations

✅ **Input Validation**
- Username and password validation
- Physical attributes validation
- Workout data validation

✅ **User-Friendly Interface**
- Clear menu options
- Descriptive prompts
- Formatted output

## Compilation & Execution

```bash
# For Windows
cd c:\Users\saisu\OneDrive\Desktop\FWD\AIFitnessApp
javac *.java
java Main

# All 7 class files will be created:
# - AIRecommendation.class
# - BMI.class
# - FitnessTracker.class
# - Main.class
# - User.class
# - Workout.class
# - AIRecommendation.class
```

## Perfect for:
- Data Structures course projects
- OOP learning and practice
- Java fundamentals demonstration
- System design practice
- Console application development

---
**Created**: March 2026
**Status**: Production Ready
**Language**: Java
**Paradigm**: Object-Oriented Programming
