package StudentInheritance;

import java.util.*;

public class Student {

    private String name;
    private int studentId;
    private String course;

    public Student(String name, int studentId, String course) {
        this.name = name;
        this.studentId = studentId;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getCourse() {
        return course;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return getName().equals(student.getName()) &&
                getStudentId() == student.getStudentId() &&
                getCourse().equals(student.getCourse());

    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getStudentId(), getCourse());
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", studentId='" + studentId + '\'' +
                ", course='" + course + '\'' +
                '}';
    }

}

