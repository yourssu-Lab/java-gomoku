package com.yourssu;


import com.yourssu.jpa.EntityManager;
import com.yourssu.jpa.Repository;
import com.yourssu.jpa.UserEntity;
import org.junit.jupiter.api.Test;

class EntityManagerTest {
    @Test
    void persist() {
        EntityManager<UserEntity, Long> entityManager = new EntityManager<>();
        Repository repository = new Repository(entityManager);
        // repository save 하고
        // merge하고

        UserEntity userEntity = new UserEntity(1L, "test", "test@test.com");
        repository.save(userEntity);
        entityManager.merge();
    }
}
