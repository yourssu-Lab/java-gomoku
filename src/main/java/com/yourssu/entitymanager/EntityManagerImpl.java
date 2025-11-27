package com.yourssu.entitymanager;

import java.util.HashMap;
import java.util.Map;

public class EntityManagerImpl implements EntityManager {

    private final Map<Long, User> persistenceContext = new HashMap<>();
    private long sequence = 1L;

    // id가 null일 때 호출 (비영속 → 영속)
    @Override
    public void persist(Object entity) {
        if (!(entity instanceof User)) {
            throw new IllegalArgumentException("일단은 User 엔티티만 지원합니다.");
        }

        User user = (User) entity;

        if (user.getId() != null) {
            throw new IllegalStateException("이미 ID가 존재하는 엔티티입니다. persist 불가.");
        }

        user.setId(sequence++);

        persistenceContext.put(user.getId(), user);

        System.out.println("[persist] 저장됨: " + user.getId() + ", " + user.getName());
    }

    // 이미 ID가 있는 객체일 때 (준영속 → 영속)
    @Override
    public <T> T merge(T entity) {
        if (!(entity instanceof User)) {
            throw new IllegalArgumentException("일단은 User 엔티티만 지원합니다.");
        }

        User detached = (User) entity;

        if (detached.getId() == null) {
            throw new IllegalStateException("ID가 없는 엔티티는 merge할 수 없습니다.");
        }

        User managed = persistenceContext.get(detached.getId());

        if (managed == null) {
            managed = new User();
            managed.setId(detached.getId());
            persistenceContext.put(managed.getId(), managed);
        }
        managed.setName(detached.getName());

        System.out.println("[merge] 병합됨: " + managed.getId() + ", " + managed.getName());

        return (T) managed;
    }

    public void printStore() {
        System.out.println("== 현재 영속성 컨텍스트 상태 ==");
        for (Map.Entry<Long, User> entry : persistenceContext.entrySet()) {
            User u = entry.getValue();
            System.out.println("id=" + u.getId() + ", name=" + u.getName());
        }
    }
}
