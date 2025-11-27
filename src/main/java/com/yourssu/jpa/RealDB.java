package com.yourssu.jpa;

import java.util.HashMap;
import java.util.Map;

public class RealDB {

    private static final Map<Object, Object> db = new HashMap<>();

    public static void push(Object key, Object instance) {
        db.put(key, instance);
    }
}
