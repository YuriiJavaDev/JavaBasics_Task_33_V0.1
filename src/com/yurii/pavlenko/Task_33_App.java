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