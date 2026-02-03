
package Lec9nheritanceandPolymorphism.MethodOverdrive.Upcasting;

public class Cat extends Animal{

    @Override
    void makeSound() {
        super.makeSound(); 
        System.out.println("meo meo");
    }
    
    
}
