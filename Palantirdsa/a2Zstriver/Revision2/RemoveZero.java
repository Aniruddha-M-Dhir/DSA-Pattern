package Palantirdsa.a2Zstriver.Revision2;

public class RemoveZero {
    static void removeZeroes(int [] arr){
    //     int ptr1 = 0;
    //     for(int i = 0;i<arr.length;i++){
    //         if(arr[i]!=0){
    //             arr[ptr1]=arr[i];
    //             ptr1++;
    //         }
    //     }
    //     while(ptr1<arr.length){
    //         arr[ptr1] = 0;
    //         ptr1++;
    //     }
    // }

    

    int ptr1 = -1;
    for(int i = 0;i<arr.length;i++){
        if(arr[i]==0){
            ptr1=i;
            break;
        }
    }
    for(int i = 1;i<arr.length;i++){
        if(arr[i]!=0){
            int temp = arr[ptr1];
            arr[ptr1] = arr[i];
            arr[i] = temp;
            ptr1++;
        }
    }
    
}
