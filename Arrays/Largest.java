// take arrray we assume arr[0] is largest number + loop compare value + arr[i] < largest + swap to largest number and store the value 


import java.util.Scanner;

public class Largest{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number of Element : ");
        int n = sc.nextInt();

        int arr [] = new int[n];

        for(int i = 0; i < n; i++){
            System.out.println("Enter Numbers  : " + i);

            arr[i] = sc.nextInt();
        }

     

        int largest = arr[0];

        for(int i = 1; i < arr.length;i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }
        System.out.println("largest Array : " + largest);

        sc.close();
    }
}