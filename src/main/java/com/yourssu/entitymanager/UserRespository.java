package com.yourssu.entitymanager;

public class UserRespository {

    private final EntityManager entityManager;

    public UserRespository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(User user) {
        if (user.getId() == null) {
            entityManager.persist(user);
        } else {
            entityManager.merge(user);
        }
    }

}
