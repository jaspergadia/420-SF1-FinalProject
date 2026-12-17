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
     * @param courseName the input course name
     */
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * Checks if two courses have the same course ID.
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
     * @return the hash code of the course
     */
    @Override
    public int hashCode() {
        if (courseId == null) {
            return 0;
        }

        return courseId.hashCode();
    }
}