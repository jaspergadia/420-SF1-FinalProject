package org.example;

import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    @Getter
    private static int nextId = 1;

    // Constructor
    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * Sets the student name in title case.
     *
     * @param studentName the input student name
     */
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * Converts the student to a string containing the student ID, name and department name.
     *
     * @return the simplified student string
     */
    public String toSimplifiedString() {
        String departmentName = null;
        if (department != null) {
            departmentName = department.getDepartmentName();
        }

        return String.format("Student{studentId='%s', studentName='%s', departmentName='%s'}",
                studentId, studentName, departmentName);
    }

    /**
     * Checks if two students have the same student ID.
     *
     * @param object the object to compare
     * @return true if both students have the same ID, otherwise false
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Student)) {
            return false;
        }

        Student student = (Student) object;
        return studentId != null && studentId.equals(student.studentId);
    }

    /**
     * Calculates the hash code based on the student ID.
     *
     * @return the hash code of the student
     */
    @Override
    public int hashCode() {
        if (studentId == null) {
            return 0;
        }

        return studentId.hashCode();
    }

    /**
     * Registers the student in a course.
     *
     * @param course the course to register
     * @return true if registered successfully, otherwise false
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.registerStudent(this);

        return true;
    }

    /**
     * Drops a registered course and removes the student's scores from it.
     *
     * @param course the course to drop
     * @return true if dropped successfully, otherwise false
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        int idx = course.getRegisteredStudents().indexOf(this);

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(idx);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(idx);
        }

        course.getFinalScores().remove(idx);

        return true;
    }

    /**
     * Converts the student to a string containing their information and registered courses.
     *
     * @return the student string
     */
    @Override
    public String toString() {
        String message = String.format(
                "Student{studentId='%s', studentName='%s', gender=%s, address=%s, department=%s, registeredCourses=[",
                studentId, studentName, gender, address, department);

        for (int idx = 0; idx < registeredCourses.size(); idx++) {
            Course course = registeredCourses.get(idx);
            String departmentName = null;

            if (course.getDepartment() != null) {
                departmentName = course.getDepartment().getDepartmentName();
            }

            message += String.format("Course{courseId='%s', courseName='%s', departmentName='%s'}",
                    course.getCourseId(), course.getCourseName(), departmentName);

            if (idx < registeredCourses.size() - 1) {
                message += ", ";
            }
        }

        message += "]}";

        return message;
    }
}