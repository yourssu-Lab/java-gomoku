package com.yourssu.entitymanager;

public class Main {
    public static void main(String[] args) {

        // EntityManager 구현체 생성
        EntityManager em = new EntityManagerImpl();

        // Repository 생성
        UserRespository userRepository = new UserRespository(em);

        // 1. 새로운 유저 (비영속 상태)
        User user1 = new User();
        user1.setName("김민수");

        System.out.println("\n=== 1. persist 테스트 (신규 저장) ===");
        userRepository.save(user1);  // persist 호출

        // 2. 준영속 객체 시뮬레이션 (새 객체이지만 ID는 있음)
        System.out.println("\n=== 2. merge 테스트 (준영속 -> 영속) ===");
        User detachedUser = new User(user1.getId(), "이름 수정됨");
        userRepository.save(detachedUser);  // merge 호출

        // 3. 새로운 유저 추가
        System.out.println("\n=== 3. 또 다른 유저 persist ===");
        User user2 = new User();
        user2.setName("박지성");
        userRepository.save(user2);

        // 4. 영속성 컨텍스트 내용 출력
        System.out.println("\n=== 4. 영속성 컨텍스트 전체 출력 ===");
        ((EntityManagerImpl) em).printStore();
    }
}
