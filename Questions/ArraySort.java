// Write a Java program to sort an array in ascending order.

// You can say:

// I used two loops to compare elements.

// If the first element is greater, I swap the values.

// I used a temporary variable for swapping.

// After all comparisons, the array becomes sorted.


public class ArraySort {

public static void main(String[] args) {

    // take array  
     int arr[] = {5,2,8,1,3};

    

     for(int i = 0; i< arr.length; i++){

        for(int j=i + 1; j< arr.length; j++){

            if(arr[i] > arr[j]){
                int temp =arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
     }

     System.out.println("Sorted Array");

     for(int i = 0; i < arr.length; i++) {
        System.out.print(arr[i] + " ");
    }
}    
}


