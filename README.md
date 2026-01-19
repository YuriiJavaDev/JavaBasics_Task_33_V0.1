# Football Match Result Recorder (JavaBasics_Task_33_V0.1)

## 📖 Description
This project simulates a basic sports scoring system. It demonstrates how to use **Relational Operators** to compare two numeric values and store the resulting truth value in a `boolean` variable.

The primary goal is to understand that comparison expressions (like `a > b`) evaluate directly to a logical state before being assigned to a variable.

## 📋 Requirements Compliance
Task 33:
**Record the result of a football match using comparison logic.**

**Requirements:**
- Declare two `int` variables: `ourScore` and `opponentScore`.
- Assign any integer values to these variables.
- Declare a `boolean` variable named `weWon`.
- `weWon` must contain the result of the comparison: `true` if `ourScore > opponentScore`, otherwise `false`.
- Output the value of `weWon` to the screen.

## 🚀 Architectural Stack
- **Relational Comparison**: Utilization of the `>` operator to generate logical data.
- **Logical State Management**: Storing comparison outcomes in `boolean` primitives.
- **Clean Code Localization**: Codebase, comments, and documentation are fully localized in English.

## 🏗️ Implementation Details
- **Dynamic Logic**: The value of `weWon` is calculated at runtime based on the provided scores.
- **Clean Code**: Adheres to international standards for naming conventions and technical documentation.
- **Direct Output**: Minimalistic approach to demonstrate variable value retrieval.

## 🛠 Features
* **Automated Decision**: The system determines the winner without manual boolean assignment.
* **Type Safety**: Proper interaction between `int` and `boolean` types through operators.

## 📋 Expected result
```text
true
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Task_33_App.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

/**
 * Task_33_App: Football Match Result Recorder.
 * Demonstrates the use of relational operators to produce
 * a boolean result based on the comparison of two integer values.
 */
public class Task_33_App {
    public static void main(String[] args) {
        // Initialize scores for our team and the opponent
        int ourScore = 3;
        int opponentScore = 1;

        // The boolean variable weWon stores the result of the comparison
        // It will be true if ourScore is strictly greater than opponentScore
        boolean weWon = ourScore > opponentScore;

        // Output the result of the match (true/false)
        System.out.println(weWon);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
