package Palantirdsa.arrays;

//check if array is sorted
public class isSorted {
    static boolean itIsSorted(int arr[], int n) {
        // int pointer = arr[0];
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }

        }
        return true;
    }

}
