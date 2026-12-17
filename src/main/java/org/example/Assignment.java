package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    @Getter
    private static int nextId = 1;

    // Constructor
    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates the average of the assignment scores, ignoring null scores.
     * @return the average score, or -1 if there are no scores
     */
    public double calcAssignmentAvg() {
        double sum = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return -1.0;
        }

        return sum / count;
    }

    /**
     * Generates a random score for each student based on the given score ranges.
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int num = random.nextInt(0, 11);
            int score;

            if (num == 0) {
                score = random.nextInt(0, 60);
            } else if (num <= 2) {
                score = random.nextInt(60, 70);
            } else if (num <= 4) {
                score = random.nextInt(70, 80);
            } else if (num <= 8) {
                score = random.nextInt(80, 90);
            } else {
                score = random.nextInt(90, 101);
            }

            scores.set(i, score);
        }
    }

    /**
     * Converts the assignment to a string with the assignment ID, name and weight.
     * @return the assignment string
     */
    @Override
    public String toString() {
        return String.format("Assignment{assignmentId='%s', assignmentName='%s', weight=%s}",
                assignmentId, assignmentName, weight);
    }
}