package org.example.test.infra.dto;

public class Person {
    private final Long id;
    private final String name;
    private final int age;

    public Person(Long id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
}