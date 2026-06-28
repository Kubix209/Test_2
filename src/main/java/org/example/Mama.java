package org.example;

import java.util.List;

public class Mama {

    private int id;
    private String name;
    private int age;
    private List<Dziecko> dzieci;

    public Mama(int id, String name, int age, List<Dziecko> dzieci) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.dzieci = dzieci;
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

    public List<Dziecko> getDzieci() {
        return dzieci;
    }

    public void dodajDziecko(Dziecko dziecko) {
        dzieci.add(dziecko);
        dziecko.setMama(this);
    }


}
