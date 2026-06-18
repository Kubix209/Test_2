package org.example;

import java.util.List;

public class Mama {

    private int id;
    private String name;
    private int age;
    private List<Dziecko> dziecko;

    public Mama(int id, String name, int age, List<Dziecko> dziecko) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.dziecko = dziecko;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public List<Dziecko> getDziecko() {
        return dziecko;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDziecko(List<Dziecko> dziecko) {
        this.dziecko = dziecko;
    }
}
