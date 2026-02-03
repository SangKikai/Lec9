package Lec9nheritanceandPolymorphism.Animal;

public class Cat extends Animal {

    @Override
    void makeSound() {
        super.makeSound();
        System.out.println("Meows Meows");
    }

}
