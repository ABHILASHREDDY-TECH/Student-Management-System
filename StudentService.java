package com.student;

import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> studentList = new ArrayList<>();

    // Add Student
    public boolean addStudent(Student student) {

        // Check duplicate ID
        for (Student s : studentList) {
            if (s.getId() == student.getId()) {
                System.out.println("Student ID already exists!");
                return false;
            }
        }

        studentList.add(student);
        return true;
    }

    // View All Students
    public void viewStudents() {

        if (studentList.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    // Search Student
    public Student searchStudent(int id) {

        for (Student s : studentList) {
            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    // Delete Student
    public boolean deleteStudent(int id) {

        Student s = searchStudent(id);

        if (s != null) {
            studentList.remove(s);
            return true;
        }

        return false;
    }

    // Update Student
    public boolean updateStudent(int id, String name, int age, String course) {

        Student s = searchStudent(id);

        if (s != null) {
            s.setName(name);
            s.setAge(age);
            s.setCourse(course);
            return true;
        }

        return false;
    }
}
