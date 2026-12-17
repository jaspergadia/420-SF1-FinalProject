package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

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
     * Converts the assignment to a string with the assignment ID, name and weight.
     * @return the assignment string
     */
    @Override
    public String toString() {
        return String.format("Assignment{assignmentId='%s', assignmentName='%s', weight=%s}",
                assignmentId, assignmentName, weight);
    }
}