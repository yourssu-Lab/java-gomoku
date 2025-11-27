package com.yourssu.controller;

import com.yourssu.model.Student;

public interface EntityManager {
    void persist(Student entity);
    Student merge(Student entity);

    void flush();
}

