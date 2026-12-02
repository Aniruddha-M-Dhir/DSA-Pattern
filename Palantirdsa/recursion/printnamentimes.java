package Palantirdsa.recursion;

public class printnamentimes {
    static void printName(int i, int n) {
        if (i > n) {
            return;
        }
        System.out.println("ani");
        printName(i + 1, n);
    }

    public static void main(String[] args) {
        printName(1, 5);
    }

}
