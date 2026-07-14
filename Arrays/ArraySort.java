public class ArraySort{
    public static void main(String [] args){
        // 1. take array 
        int arr[] = {3 , 10 , 30 , 50 ,55};

        // 2. take 2 loop to compare the values

        for(int i = 0; i < arr.length; i++){
            for(int j = i+1; j < arr.length; j++){

                if(arr[i] > arr[j]){
                    
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                 }
            }
        }

        for(int i = 0; i < arr.length; i++){
            System.out.println("Sorted Array :"  + arr[i] +" ");
        }


    }
}