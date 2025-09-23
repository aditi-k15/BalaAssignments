abstract class Animal {
    String name;
    int age;
    static int counter = 0;
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
        counter++;
    }
    public void eat() {
        System.out.println(name + " is eating.");
    }
    public abstract void makeSound();
    public abstract void move();
}
interface Flyable {
    void fly();
}
interface Swimmable {
    void swim();
}
class Bird extends Animal implements Flyable {
    public Bird(String name, int age) {
        super(name, age);
    }
    public void makeSound() {
        System.out.println(name + " chirps.");
    }
    public void move() {
        System.out.println(name + " hops around.");
    }
    public void fly() {
        System.out.println(name + " flies in the sky.");
    }
}
class Fish extends Animal implements Swimmable {
    public Fish(String name, int age) {
        super(name, age);
    }
    public void makeSound() {
        System.out.println(name + " makes bubbles.");
    }
    public void move() {
        System.out.println(name + " swims in water.");
    }
    public void swim() {
        System.out.println(name + " is swimming.");
    }
}
class Duck extends Animal implements Flyable, Swimmable {
    public Duck(String name, int age) {
        super(name, age);
    }
    public void makeSound() {
        System.out.println(name + " quacks.");
    }
    public void move() {
        System.out.println(name + " waddles.");
    }
    public void fly() {
        System.out.println(name + " can fly short distances.");
    }
    public void swim() {
        System.out.println(name + " swims happily.");
    }
}
class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
    }
    public void makeSound() {
        System.out.println(name + " meows.");
    }
    public void move() {
        System.out.println(name + " runs around.");
    }
}
class ZooKeeper {
    public void feedAllAnimals(Animal[] animals) {
        for (Animal a : animals) {
            a.eat();
        }
    }
    public void makeAnimalSound(Animal animal) {
        animal.makeSound();
    }
}
public class Zoo {
    public static void main(String[] args) {
        Animal b = new Bird("Sparrow", 2);
        Animal f = new Fish("Goldfish", 1);
        Animal d = new Duck("Donald", 3);
        Animal c = new Cat("Tom", 4);
        Animal[] animals = {b, f, d, c};
        ZooKeeper zk = new ZooKeeper();
        zk.feedAllAnimals(animals);
        for (Animal a : animals) {
            zk.makeAnimalSound(a);
            a.move();
        }
    }
}
 