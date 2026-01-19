import java.util.Scanner;

public class EIPOINT {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int n = sc.nextInt();
        returnOfScore(n);
    }

    public static void returnOfScore(int n) {
        int score = n;
        int[] scores = { 90, 85, 80, 75, 70, 65, 60, 55, 53, 52, 50, 0 };
        String[] grades = { "A", "A-", "B+", "B", "B-", "C+", "C", "C-", "D+", "D", "D-", "F" };
        for (int i = 0; i < scores.length; i++) {
            if (score >= scores[i]) {
                System.out.println(grades[i]);
                break;
            }
        }
    }
}
