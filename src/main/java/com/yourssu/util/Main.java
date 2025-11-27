package com.yourssu.util;

import java.util.HashMap;
import java.util.Map;

@Entity
class User {
    @Id
    Long id;

    String name;

    public User() {
    }

    public User(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

