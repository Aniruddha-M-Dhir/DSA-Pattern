package Palantirdsa.arrays;

public class twoSum {
    static int exists(int arr[], int n,int k){
        int start = 0;
        for(int i = start+1;i<n;i++){
            if(arr[start]+arr[i]!=k){
                start++;
                
            }
        }
        return start, i;
        

    }

}
