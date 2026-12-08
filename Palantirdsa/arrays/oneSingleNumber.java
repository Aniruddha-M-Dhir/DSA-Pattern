package Palantirdsa.arrays;

//array of numbers where all entries are in pairs except one, return the lone number. arr [] = [1,1,2,2,3,4,4,5,5]
public class oneSingleNumber {

    static int loneNum(int arr[], int n) {
    //     int xor = 0;
    //     for (int i = 0; i < n; i++) {
    //         xor = xor ^ arr[i];

    //     }
    //     return xor;
    // }




    int xor = 0;
    for(int i = 0;i<n;i++){
        xor = xor^arr[i];

    }
    return xor;


}
