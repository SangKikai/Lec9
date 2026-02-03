package Lec9nheritanceandPolymorphism.MethodOverdrive.Polymorphisism;

public class Dogs extends Animal {

    @Override
    void makeSound() {
        super.makeSound();
        System.out.println("Barks Barks");
    }

}
