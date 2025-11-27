package com.yourssu.jpa;

public class Repository {
    private final EntityManager<UserEntity, Long> entityManager;

    public Repository(EntityManager<UserEntity, Long> entityManager) {
        this.entityManager = entityManager;
    }

    public UserEntity save(UserEntity entity) {
        return entityManager.persist(entity.getId(), entity);
    }
}
