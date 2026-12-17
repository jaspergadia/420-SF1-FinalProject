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
}