package Lec9nheritanceandPolymorphism.Super.Dog;

public class Husky extends Dog {

    void displayInfomation() {
        super.displayPrice();
        System.out.println("Husky price is 1500 USD");
    }

}
