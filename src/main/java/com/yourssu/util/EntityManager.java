package com.yourssu.util;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class EntityManager {
    private final Map<Class<?>, Map<Object, Object>> storage;

    public EntityManager(Map<Class<?>, Map<Object, Object>> storage) {
        this.storage = storage;
    }

    private final Map<Class<?>, Map<Object, Object>> persistenceContext = new HashMap<>();
    private final Map<Class<?>, Long> sequences = new HashMap<>();

    public void persist(Object entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }

        Class<?> entityClass = entity.getClass();
        Field idField = findIdField(entityClass);

        try {
            idField.setAccessible(true);
            Object id = idField.get(entity);

            if (id == null || (id instanceof Long && (Long) id == 0)) {
                id = generateId(entityClass);
                idField.set(entity, id);
            }

            persistenceContext.computeIfAbsent(entityClass, k -> new HashMap<>())
                    .put(id, entity);

        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access ID field", e);
        }
    }

    public void flush() {
        for (var entry : persistenceContext.entrySet()) {
            Class<?> entityClass = entry.getKey();
            Map<Object, Object> entities = entry.getValue();

            storage.computeIfAbsent(entityClass, k -> new HashMap<>())
                    .putAll(entities);
        }
        persistenceContext.clear();
    }

    public <T> T find(Class<T> entityClass, Object id) {
        Map<Object, Object> storageMap = storage.get(entityClass);
        if (storageMap == null) {
            return null;
        }
        return entityClass.cast(storageMap.get(id));
    }

    private Field findIdField(Class<?> clazz) {
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(Id.class)) {
                return field;
            }
        }
        Class<?> superClass = clazz.getSuperclass();
        if (superClass != null && superClass != Object.class) {
            return findIdField(superClass);
        }
        throw new IllegalStateException("No @Id field found in " + clazz.getName());
    }

    private Long generateId(Class<?> entityClass) {
        Long current = sequences.getOrDefault(entityClass, 0L);
        sequences.put(entityClass, current + 1);
        return current + 1;
    }

    public void clear() {
        storage.clear();
        persistenceContext.clear();
        sequences.clear();
    }
}
