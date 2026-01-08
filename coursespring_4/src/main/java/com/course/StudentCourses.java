package com.course;
import java.util.List;


public class StudentCourses {

    private String rollNo;
    private String name;
    private List<String> courses;

    // No-arg constructor (required for Spring XML)
    public StudentCourses() {
    }

    // Setters
    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;
    }

    // ✅ Override toString instead of print()
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(rollNo)
          .append(" | ")
          .append(name)
          .append(" | courses=")
          .append(courses == null ? 0 : courses.size());

        if (courses != null) {
            for (String c : courses) {
                sb.append("\n  - ").append(c);
            }
        }
        return sb.toString();
    }
}
