import java.io.*;

public class Main {
    static int[] dp;

    static void init() {
        dp = new int[100_001];
        dp[0] = dp[1] = dp[3] = -1;
        dp[2] = 1;
        dp[4] = 2;
        dp[5] = 1;
        dp[6] = 3;
        dp[7] = 2;
        dp[8] = 4;

        for (int i = 9; i <= 100000; i++) {
            dp[i] = Math.min(dp[i-2] + 1, dp[i-5] + 1);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        init();

        int N = Integer.parseInt(br.readLine());
        System.out.println(dp[N]);
    }
}