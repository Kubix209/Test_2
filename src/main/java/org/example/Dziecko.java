package org.example;

public class Dziecko {

    private int id;
    private String sex;
    private String name;
    private String birthDate;
    private int weight;
    private int height;
    private Mama mama;

    public Dziecko(int id, String sex, String name, String birthDate, int weight, int height, Mama mama) {
        this.id = id;
        this.sex = sex;
        this.name = name;
        this.birthDate = birthDate;
        this.weight = weight;
        this.height = height;
        this.mama = mama;
    }

    public int getId() {
        return id;
    }

    public String getSex() {
        return sex;
    }

    public String getName() {
        return name;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public int getWeight() {
        return weight;
    }

    public int getHeight() {
        return height;
    }

    public Mama getMama() {
        return mama;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setMama(Mama mama) {
        this.mama = mama;
    }
}
