
package Lec9nheritanceandPolymorphism.MethodOverdrive.Polymorphisism;

public class Cats extends Animal{

    @Override
    void makeSound() {
        super.makeSound(); 
        System.out.println("Meows Meows");
    }
    
    
}
