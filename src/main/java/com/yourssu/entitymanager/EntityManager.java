package com.yourssu.entitymanager;

public interface EntityManager {
    public void persist(Object entity);
    public <T> T merge(T entity);
}
