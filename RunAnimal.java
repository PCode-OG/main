import java.util.Scanner;

public class RunAnimal {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

        Animal animal = null;

        while (animal == null) {
            System.out.println("Choose your Animal. Type B for Bird, C for Cat, or D for Dog: ");
        String choice = sc.nextLine();

        if (choice.equalsIgnoreCase("B")) {
            animal = new Bird();
        } else if (choice.equalsIgnoreCase("C")) {
            animal = new Cat();
        } else if (choice.equalsIgnoreCase("D")) {
            animal = new Dog();
        } else {
            System.out.println("Invalid choice. Please try again.");
        }
        }
        animal.eat();
        animal.sleep();
        animal.makeSound();
        sc.close();
    }
}
    abstract class Animal {
        public abstract void eat();
        public abstract void sleep();
        public abstract void makeSound();   
    }
    class Bird extends Animal {
        public void eat() {
            System.out.println("Birds love to eat seeds and sleep for 10-12 hours a day.");
        }
        public void sleep() {
            System.out.println("Birds sleep in nests or roosts.");
        }
        public void makeSound() {
            System.out.println("Tweet tweet tweet!");
        }
    }
    class Cat extends Animal {
        public void eat() {
            System.out.println("Cats love to eat fish and sleep for 12-16 hours a day.");
        }
        public void sleep() {
            System.out.println("Cats sleep in cozy spots like beds or couches.");
        }
        public void makeSound() {
            System.out.println("Meow, meoww. Purrrr.");
        }
    }
    class Dog extends Animal {
        public void eat() {
            System.out.println("Dogs love to eat meat and sleep for 12-14 hours a day.");
        }
        public void sleep() {
            System.out.println("Dogs sleep in kennels or on beds.");
        }
        public void makeSound() {
            System.out.println("Arf, arf arf!");
        }
    }