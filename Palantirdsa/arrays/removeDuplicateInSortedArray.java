package Palantirdsa.arrays;

public class removeDuplicateInSortedArray {
    static int removeDuplicate(int arr[], int n) {
        int i = 0;
        for (int j = 1; j < n; j++) {
            if (arr[j] != arr[i]) {
                arr[i] = arr[j];
                i++;
            }
        }
        return i + 1;

    }

}
