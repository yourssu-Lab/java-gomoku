package com.yourssu.jpa;

public class EntityManager<T, ID> {
    private final PersistenceContext<T, ID> persistenceContext = new PersistenceContext<>();

    public T persist(ID id, T entity) {
        persistenceContext.save(id, entity);
        return entity;
    }

    public void merge() {
        persistenceContext.merge();
    }
}
