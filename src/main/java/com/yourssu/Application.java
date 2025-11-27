package com.yourssu;

import com.yourssu.controller.Controller;
import com.yourssu.util.Entity;
import com.yourssu.util.EntityManager;
import com.yourssu.util.Id;

import java.util.HashMap;
import java.util.Map;
@Entity
class User {
    @Id
    Long id;

    String name;

    public User() {
    }

    public User(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

@Entity
class Post {
    @Id
    Long id;

    String title;

    String content;

    public Post() {
    }

    public Post(String title, String content) {
        this.title = title;
        this.content = content;
    }

    @Override
    public String toString() {
        return "Post{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                '}';
    }
}

public class Application {
    public static void main(String[] args) {
        Map<Class<?>, Map<Object, Object>> table = new HashMap<>();

        EntityManager em = new EntityManager(table);
        User citrus = new User("citrus");
        User max = new User("max");

        em.persist(citrus);
        em.persist(max);

        Post citrusPost1 = new Post("밤을 잘 새는법","폭력적인 카페인을 때려 넣는다");
        Post maxPost2 = new Post("피곤을 없애는 방법", "피곤하지 않다 생각하기");

        em.persist(citrusPost1);
        em.persist(maxPost2);

        em.flush();

        table.forEach((key, value) -> {
            System.out.println("Key: " + key + ", Value: " + value);
        });
    }
}
