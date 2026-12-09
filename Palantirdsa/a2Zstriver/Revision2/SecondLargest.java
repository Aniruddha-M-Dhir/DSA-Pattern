package Palantirdsa.a2Zstriver.Revision2;

public class SecondLargest {
    static int secondLargest(int[] arr) {
        if (arr.length == 0) {
            return -1;
        }
        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] < largest) {
                secondLargest = arr[i];
            }

        }
        if (secondLargest == Integer.MIN_VALUE) {
            return -1;
        }

        return secondLargest;
    }

}
