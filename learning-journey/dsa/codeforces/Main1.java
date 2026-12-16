import java.util.*;
public class Main1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] scores = new int[n];
        for (int i = 0; i < n; i++) {
            scores[i] = sc.nextInt();
        }

        int cutoff = scores[k - 1];
        int advancing = 0;

        for (int score : scores) {
            if (score > 0 && score >= cutoff) {
                advancing++;
            }
        }

        System.out.println(advancing);
        sc.close();
    }
}
