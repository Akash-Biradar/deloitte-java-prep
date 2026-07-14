/* 
Find Largest Number in Array:
Interview Question

Find the largest number in an array.

Step-by-Step Thinking

1.Store numbers in array.

2.Assume first element is largest.

3.Compare with remaining elements.

Code:

 */

public class Largest {
    public static void main(String[] args) {
        // create one arrya
        int arr[] ={10,45,22,89,5};

        // Assume the first number is larger number 
        int largest = arr[0];

        // Compare with remaining elements.
        for(int i = 1; i <arr.length;i++){
            if(arr[i] > largest ){
                largest = arr[i];
            }
        }
        System.out.println("Largest Number : "+largest);

    }
}


