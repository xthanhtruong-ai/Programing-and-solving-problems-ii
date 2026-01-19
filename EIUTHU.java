import java.util.Scanner;

public class EIUTHU {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String S = sc.nextLine();
        String T = sc.nextLine();
        eiuTHU(S, T);

    }

    public static void eiuTHU(String S, String T) {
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
}
