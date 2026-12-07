package Task2_4;

public class Animal {
    private String name;
    static int animalCount = 0;
    public Animal(String name) {
        this.name = name;
        animalCount++;
    }
    public String getName() {
        return name;
    }
}
class Dog extends Animal{
    public Dog(String name) {
        super(name);
        dogCount++;
    }
    static int dogCount = 0;
    public void run(int distance) {
        if (distance <= 500) {
            System.out.println(getName() + " пробежал " + distance + "м.");
        }
        else {
            System.out.println(getName() + " не может пробежать " + distance + "м.");
        }
    }
    public void swim(int distance) {
        if (distance <= 10) {
            System.out.println(getName() + " проплыл " + distance + "м. ");
        }
        else {
            System.out.println(getName() + " не может проплыть " + distance + "м. ");
        }
    }
}
class Cat extends Animal {
    private boolean full = false;
    public Cat(String name) {
        super(name);
        catCount++;
    }

    static int catCount = 0;

    public void run(int distance) {
        if (distance <= 200) {
            System.out.println(getName() + " пробежал " + distance + "м.");
        } else {
            System.out.println(getName() + " не может пробежать " + distance + "м.");
        }
    }

    public void swim(int distance) {
        System.out.println(getName() + " не умеет плавать");
    }
    public void eat (Bowl bowl, int amount) {
        if (full == false && bowl.takeFood(amount)) {
         full = true;
        }
    }
    public boolean isFull() {
        return full;
    }
}
