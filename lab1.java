import java.util.*;

public class lab1 {
    static Scanner sc = new Scanner(System.in);

    public static void returnOfScore(int n) {
        int[] scores = { 90, 85, 80, 75, 70, 65, 60, 55, 50, 0 };
        String[] grades = {
                "A", "A-", "B+", "B", "B-",
                "C+", "C", "C-", "D+", "D-", "F"
        };

        for (int i = 0; i < scores.length; i++) {
            if (n >= scores[i]) {
                System.out.println(grades[i]);
                break;
            }
        }
    }

    public static void EIUTHU(String S, String T) {
        int maxOverlap = 0;
        int minLen = Math.min(S.length(), T.length());

        for (int k = 1; k <= minLen; k++) {
            if (S.substring(S.length() - k).equals(T.substring(0, k))) {
                maxOverlap = k;
            }
        }

        int result = S.length() + T.length() - maxOverlap;
        System.out.println(result);
    }

    public static void EveryNums() {

        int T = sc.nextInt();

        while (T-- > 0) {
            int m = sc.nextInt();
            int n = sc.nextInt();

            boolean[] check = new boolean[n + 1];

            for (int i = 0; i < m; i++) {
                int x = sc.nextInt();
                if (x >= 1 && x <= n) {
                    check[x] = true;
                }
            }

            boolean ok = true;
            for (int i = 1; i <= n; i++) {
                if (!check[i]) {
                    ok = false;
                    break;
                }
            }

            System.out.println(ok ? "Yes" : "No");
        }

    }

    // increase decrease or none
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

    public static void increaseDecreaseNone() {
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

    public static boolean checkTriangle(int a, int b, int c) {
        return (a + b > c);
    }

    public static void howmanyTriangles() {
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        int count = 0;
        for (int i = 0; i < n - 2; i++) {
            int k = i + 2;
            for (int j = i + 1; j < n - 1; j++) {
                while (k < n && checkTriangle(arr[i], arr[j], arr[k])) {
                    k++;
                }
                count += k - j - 1;
            }

        }
        System.out.println(count);
    }

    public static void main(String[] args) {

       double res=10.0046d;
       System.out.printf("%.2f",res);
       System.out.println(Math.round(res*100)/100.0);

    }
}
