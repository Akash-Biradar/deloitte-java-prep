// find the duplicate values or print 

public class Duplicate{
    public static void main(String [] args){

        int arr[] = {33 , 55 , 34, 33 , 36, 55};

        for(int i = 0; i < arr.length; i++){
            for(int j= i+1; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    System.out.println(arr[i]);
                }
            }
        }
    }
}