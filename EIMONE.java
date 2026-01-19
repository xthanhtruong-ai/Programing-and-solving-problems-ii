import java.util.Scanner;

public class EIMONE {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        int n = sc.nextInt();
        returnMoney(n);
    }

    public static void returnMoney(int n) {
        int m = n;
        int count;
        int[] denoms = { 20, 10, 5, 1 };
        for (int d : denoms) {
            count = m / d;
            m = m % d;
            if (count > 0) {
                System.out.println(d + " " + count);
            }
        }
    }
}
