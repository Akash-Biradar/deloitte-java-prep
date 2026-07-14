An abstract class is class that cannot be instantiated and may contain abstract METHOD (methods without body)



abstract class Animal{
    abstract void Sound(); // abstract method 
    
    void eat(){
        System.out.println("Eating");
    }
}



public class Dog  extends Animal{
    void Sound(){
        System.out.println("Dog barking ");
    }

    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.eat();
        d1.Sound();

    }     
}