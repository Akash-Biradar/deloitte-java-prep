/* 
Count Vowels in String
Interview Question

Count vowels in a string.

Step-by-Step Thinking :

1.Take string.

2.Loop through characters.

3.Check if character is a,e,i,o,u.


*/

// code:


public class Vowels{
    public static void main(String[] args) {
        String str = "Hello World";
        int count = 0;

        for(int i = 0 ; i < str.length(); i++){
            char ch = Character.toLowerCase(str.charAt(i));

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                count++;
            }
        }
        System.out.println("Vowels count : " + count);
    }
}