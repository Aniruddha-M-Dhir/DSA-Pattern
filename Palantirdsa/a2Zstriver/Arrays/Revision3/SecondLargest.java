package Palantirdsa.a2Zstriver.Arrays.Revision3;

public class SecondLargest {
    static int secondLargest(int [] arr){
        int largest = arr[0];
        int sLargest = Integer.MIN_VALUE;
        for(int i = 0;i<arr.length;i++){
            if(arr[i]>largest){
                sLargest = largest;
                largest = arr[i];
            }
            else if(arr[i]> sLargest && arr[i]<largest ){
                sLargest  = arr[i];
            }
        }
        if(sLargest == Integer.MIN_VALUE){
            return -1;
        }
        return sLargest;
    }
    
}
