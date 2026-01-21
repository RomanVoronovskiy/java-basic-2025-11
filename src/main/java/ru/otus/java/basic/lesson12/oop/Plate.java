package ru.otus.java.basic.lesson12.oop;

public class Plate {
    private int food;

    public Plate(int food) {
        this.food = food;
    }

    public int getFood() {
        return food;
    }

    public void setFood(int food) {
        this.food = food;
    }

    @Override
    public String toString() {
        return "Plate{" +
                "food=" + food +
                '}';
    }


    public boolean decreaseFood(int i) {
        if(food-i < 0){
            food=0;
            return false;
        }else{
            food-=i;
            return true;
        }
    }

    public void increaseFood(int i) {
        food +=i;
    }
}
