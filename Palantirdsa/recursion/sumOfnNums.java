package Palantirdsa.recursion;

public class sumOfnNums {
    static int total = 0;

    static void sumofnNums(int i, int n) {
        if (i > n) {
            System.out.println(total);
            return;
        }
        total = total + i;
        sumofnNums(i + 1, n);

    }

    public static void main(String[] args) {
        sumofnNums(1, 5);
        // System.out.println(total);
    }

}
