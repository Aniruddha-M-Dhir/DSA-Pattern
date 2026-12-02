package Palantirdsa.recursion;

//print linearly from 1 to N
public class printlinearlyfrom1toN {
    // print linearly from 1 to N
    static void printNum(int i, int n) {
        if (i > n) {
            return;
        }
        System.out.println(i);
        printNum(i + 1, n);
    }

    // reverse print from n to 1
    static void printRevNum(int i, int n) {
        if (n < i) {
            return;
        }
        System.out.println(n);
        printRevNum(i, n - 1);
    }

    public static void main(String[] args) {
        printRevNum(1, 10);
    }

}
