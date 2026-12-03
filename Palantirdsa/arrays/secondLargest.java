package Palantirdsa.arrays;
// find second largest element in array

public class secondLargest {
    static int sLargest(int arr[], int n) {
        int largest = arr[0];
        int secondLargest = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];

            } else if (arr[i] > secondLargest && arr[i] < largest) {
                secondLargest = arr[i];
            }
        }
        return secondLargest;

    }

}
