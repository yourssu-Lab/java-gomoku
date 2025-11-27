package com.yourssu;

import com.yourssu.controller.Controller;
import com.yourssu.controller.EntityManager;
import com.yourssu.controller.StudentManager;
import com.yourssu.model.Student;

import java.util.HashMap;
import java.util.Map;

public class Application {
    public static void main(String[] args) {
        final Map<Long, Student> studentDB = new HashMap<>();

        Student ducks = new Student(1L, "Ducks", "Computer Science");
        Student emin = new Student(2L, "Emin", "Mathematics");
        Student citrus = new Student(3L, "Citrus", "Physics");

        EntityManager studentManager = new StudentManager(studentDB);

        studentManager.persist(ducks);
        studentManager.persist(emin);
        studentManager.persist(citrus);

        System.out.println("before flush - current DB members:");
        for (Student student : studentDB.values()) {
            System.out.println("ID: " + student.getId());
        }

        studentManager.flush();

        System.out.println("after flush - current DB members:");
        for (Student student : studentDB.values()) {
            System.out.println("ID: " + student.getId() + ", Name: " + student.getName() + ", Major: " + student.getMajor());
        }
    }
}
