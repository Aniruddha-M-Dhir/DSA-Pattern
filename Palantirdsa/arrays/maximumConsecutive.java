package Palantirdsa.arrays;

//maximum consecutive numbers , return max 
public class maximumConsecutive {
    static int maxConsecutive(int arr[], int n) {
        int currentCount = 0;
        int max = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 1) {
                currentCount++;
                max = Math.max(max, currentCount);

            } else {

                currentCount = 0;

            }

        }
        return max;

    }
}