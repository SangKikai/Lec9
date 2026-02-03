
package Lec9nheritanceandPolymorphism.MethodOverdrive.Upcasting;

public class Proccesor {
    public static void main(String[] args) {
        Animal[] animals = new Animal[3];
        animals[0] = new Dogs();
        animals[1] = new Cat();
        animals[2] = new Dogs();
        for (int i = 0 ; i < 3 ; i++){
            animals[i].makeSound();
        }
    }
}
