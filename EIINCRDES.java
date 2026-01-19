import java.util.Scanner;

public class EIINCRDES {
    static Scanner sc = new Scanner(System.in);

    public static boolean increaseArray(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i] <= a[i - 1])
                return false;

        }
        return true;
    }

    public static boolean decreaseArray(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i] >= a[i - 1])
                return false;

        }
        return true;
    }

    public static void main(String[] args) {
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (increaseArray(arr)) {
            System.out.println("increasing");
        } else if (decreaseArray(arr)) {
            System.out.println("decreasing");
        } else {
            System.out.println("none");
        }

    }
}
