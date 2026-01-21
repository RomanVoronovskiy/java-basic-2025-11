package ru.otus.java.basic.lesson12.oop;

public class Main {
    public static void main(String[] args) {
        Cat boris = new Cat("Борис",10);
        System.out.println(boris);
        Plate plate = new Plate(9);

        boris.eat(plate);
        System.out.println(boris);
        System.out.println(plate);
    }
}
