// class is blueprint or templete used to create object And it defines the properties and behaviours or methods 

public class Student{

    // Properties / Variables 

 private String name = "Akash";
 int age = 21;
    // methods 
 void show(){
    System.out.println(name +"  "+ age);
 }
    // constructor
 public Student(){
    System.out.println("construtor");
 }


 public static void main(String [] args){
    // Object crearte using new keyword And we can create multiple object with diffrent name of object 

    Student s1 = new Student();
    s1.show();
 }

}