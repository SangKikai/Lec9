
package Lec9nheritanceandPolymorphism.MethodOverdrive.Upcasting;

public class Dogs extends Animal{

    @Override
    void makeSound() {
        super.makeSound(); 
        System.out.println("Barks Barks");
    }
    
    
}
