public class Animal{
    void eat(){
        System.out.println("Eating");
    }

}

class Dog extends Animal{
    void bark(){
        System.out.println("Dog Barking");
    }

    public static void main(String[] args) {
        Dog b1 = new Dog();
        b1.eat();
        b1.bark();
    }
}