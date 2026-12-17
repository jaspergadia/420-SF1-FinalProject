package org.example;

import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;

    @Getter
    private static int nextId = 1;

    // Constructor
    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * Sets the course name in title case.
     *
     * @param courseName the input course name
     */
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * Checks if two courses have the same course ID.
     *
     * @param object the object to compare
     * @return true if both courses have the same ID, otherwise false
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Course)) {
            return false;
        }

        Course course = (Course) object;
        return courseId != null && courseId.equals(course.courseId);
    }

    /**
     * Calculates the hash code based on the course ID.
     *
     * @return the hash code of the course
     */
    @Override
    public int hashCode() {
        if (courseId == null) {
            return 0;
        }

        return courseId.hashCode();
    }

    /**
     * Checks if the sum of all assignment weights is equal to 100.
     *
     * @return true if the total weight is 100, otherwise false
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        return Math.abs(sum - 100) < 0.00001;
    }

    /**
     * Adds a new assignment with an empty score for each registered student.
     *
     * @param assignmentName the name of the assignment
     * @param weight         the weight of the assignment
     * @return true after adding the assignment
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        for (int i = 0; i < finalScores.size(); i++) {
            finalScores.set(i, null);
        }

        assignments.add(assignment);
        return true;
    }

    /**
     * Registers a student and initializes their assignment and final scores.
     *
     * @param student the student to register
     * @return true if registered successfully, otherwise false
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);
        return true;
    }

    /**
     * Calculates the weighted average score of each registered student.
     *
     * @return an array containing the weighted averages of all students
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int idx = 0; idx < registeredStudents.size(); idx++) {
            double sum = 0;
            boolean valid = isAssignmentWeightValid();

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(idx);

                if (score == null) {
                    valid = false;
                    break;
                }

                sum += score * assignment.getWeight() / 100;
            }

            if (valid) {
                averages[idx] = (int) Math.round(sum);
            } else {
                averages[idx] = -1;
            }
        }

        return averages;
    }

    /**
     * Generates random assignment scores and calculates each student's final score.
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        for (int idx = 0; idx < averages.length; idx++) {
            if (averages[idx] == -1) {
                finalScores.set(idx, null);
            } else {
                finalScores.set(idx, averages[idx]);
            }
        }
    }

    /**
     * Generates a formatted table of student scores and assignment averages.
     *
     * @return the formatted scores table
     */
    public String getScoresTable() {
        String message = String.format("Course: %s(%s)%n", courseName, courseId);

        // Table headings
        message += String.format("%25s", "");

        for (Assignment assignment : assignments) {
            message += String.format("%15s", assignment.getAssignmentName());
        }

        message += String.format("%15s%n", "Final Score");

        // Student scores
        for (int idx = 0; idx < registeredStudents.size(); idx++) {
            message += String.format("%25s", registeredStudents.get(idx).getStudentName());

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(idx);

                if (score == null) {
                    message += String.format("%15s", "-");
                } else {
                    message += String.format("%15d", score);
                }
            }

            Integer finalScore = finalScores.get(idx);

            if (finalScore == null) {
                message += String.format("%15s%n", "-");
            } else {
                message += String.format("%15d%n", finalScore);
            }
        }

        // Assignment averages
        message += String.format("%25s", "Average");

        for (Assignment assignment : assignments) {
            double avg = assignment.calcAssignmentAvg();

            if (avg == -1) {
                message += String.format("%15s", "-");
            } else {
                message += String.format("%15.0f", avg);
            }
        }

        message += String.format("%n");

        return message;
    }

    /**
     * Displays the student scores and assignment averages.
     */
    public void displayScores() {
        System.out.print(getScoresTable());
    }

    /**
     * Converts the course to a string containing its ID, name, credits and department name.
     *
     * @return the simplified course string
     */
    public String toSimplifiedString() {
        String departmentName = null;

        if (department != null) {
            departmentName = department.getDepartmentName();
        }

        return String.format("Course{courseId='%s', courseName='%s', credits=%s, departmentName='%s'}",
                courseId, courseName, credits, departmentName);
    }

    /**
     * Converts the course to a string containing its information, assignments,
     * registered students and assignment weight validity.
     *
     * @return the course string
     */
    @Override
    public String toString() {
        String departmentName = null;

        if (department != null) {
            departmentName = department.getDepartmentName();
        }

        String message = String.format(
                "Course{courseId='%s', courseName='%s', credits=%s, departmentName='%s', assignments=%s, registeredStudents=[",
                courseId, courseName, credits, departmentName, assignments);

        for (int idx = 0; idx < registeredStudents.size(); idx++) {
            message += registeredStudents.get(idx).toSimplifiedString();

            if (idx < registeredStudents.size() - 1) {
                message += ", ";
            }
        }

        message += "]}";
        message += String.format("%nAssignment weight valid: %s", isAssignmentWeightValid());

        return message;
    }
}