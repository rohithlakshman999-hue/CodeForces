import java.util.*;
 
public class DFlowers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[][] arr = new int[n][2];
        int MOD = 1_000_000_007;
 
        for (int i = 0; i < n; i++) {
            arr[i][0] = sc.nextInt();
            arr[i][1] = sc.nextInt();
        }
 
        int[] dp = new int[100001];
        int[] p = new int[100001];
        dp[0] = 1;
 
        for (int i = 1; i <= 100000; i++) {
            dp[i] = dp[i - 1];
            if (i >= k) {
                dp[i] = (dp[i] + dp[i - k]) % MOD;
            }
            p[i] = (p[i - 1] + dp[i]) % MOD;
        }
 
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int a = arr[i][0];
            int b = arr[i][1];
            int answer = (p[b] - p[a - 1] + MOD) % MOD;
            output.append(answer).append('
');
        }
 
        System.out.print(output);
    }
}