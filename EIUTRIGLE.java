import java.util.Arrays;
import java.util.Scanner;

public class EIUTRIGLE {

    static Scanner sc = new Scanner(System.in);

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
        howmanyTriangles();
    }
}
