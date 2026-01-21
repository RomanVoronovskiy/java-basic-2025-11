package ru.otus.java.basic.lesson12.oop;

public class Cat {
    private String name;
    private int age;

    private boolean isHungry;

    public Cat(String name, int age) {
        this.name = name;
        this.age = age;
        isHungry = true;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isHungry() {
        return isHungry;
    }

    public void setHungry(boolean hungry) {
        isHungry = hungry;
    }


    @Override
    public String toString() {
        return "Кот{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", isHungry=" + isHungry +
                '}';
    }

    public void eat(Plate plate) {
        if (isHungry) {
            System.out.println("кот начал есть: " + name);
            boolean f = plate.decreaseFood(10);
            if(f) {
                isHungry = false;
            }
        } else {
            System.out.println("кот не голоден: " + name);
        }
    }
}
