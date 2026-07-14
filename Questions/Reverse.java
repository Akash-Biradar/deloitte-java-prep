/* 
Reverse a String
Interview Question

Write a Java program to reverse a string.

Step-by-Step Thinking

1 . Take a string.

2 . Convert it to characters.

3 . Read it from the last index to the first.

4 . Print each character.

*/


// CODE:


// public class Reverse{
//     public static void main(String[] args) {
//         String Str = "java";
//         String reverse = "";

//         for(int i = Str.length() - 1; i>=0; i-- ){
//             reverse = reverse + Str.charAt(i);
//         }

//         System.out.println(reverse);
//     }
// }




// revers Stirng 
import java.util.Scanner;

public class Reverse{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String : ");
        
        String str = sc.nextLine();
        String reverse= "";

        for(int i = str.length()-1; i >=0; i--){
            reverse = reverse + str.charAt(i);
        }

        System.out.println(reverse);
    }
}