// Inhritance is an OOPS Concept where one class acquires the properties and behaviros of another class using extends keyword 

// ex  : Perent to Child 

// child class inherits Eye Colour , Height , Features from Parents

class Animal{
    void eat(){
        System.out.println("Eating");
    }
}

class Dog extends Animal{
    void bark(){
        System.out.println("Dog eats Bonds");
    }

    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.eat();
        d1.bark();
    }
}