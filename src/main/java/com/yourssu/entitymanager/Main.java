package com.yourssu.entitymanager;

public class Main {
    public static void main(String[] args) {

        EntityManager em = new EntityManagerImpl();
        UserRespository userRepository = new UserRespository(em);

        User user1 = new User();
        user1.setName("피키");

        System.out.println("persist test");
        userRepository.save(user1);

        System.out.println("merge test");
        User detachedUser = new User(user1.getId(), "이름 수정");
        userRepository.save(detachedUser);

        System.out.println("또 다른 유저 persist");
        User user2 = new User();
        user2.setName("로건");
        userRepository.save(user2);

        System.out.println("영속성 컨텍스트 전체 출력");
        ((EntityManagerImpl) em).printStore();
    }
}
