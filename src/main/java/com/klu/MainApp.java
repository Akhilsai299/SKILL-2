package com.klu;

import com.klu.dao.StudentDAO;
import com.klu.entity.Student;

public class MainApp {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        // Insert
        Student s1 = new Student("Laptop","Dell Laptop",50000,10);
        dao.insertStudent(s1);

        // Retrieve
        Student s = dao.getStudent(1);
        System.out.println("Product Name: "+s.getName());

        // Update
        dao.updateStudent(1,55000);

        // Delete
        dao.deleteStudent(1);

        System.out.println("Operations Completed");
    }
}