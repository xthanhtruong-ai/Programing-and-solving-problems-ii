import java.util.Scanner;

public class EIEVERYN {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        EveryNums();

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

}
