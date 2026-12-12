import java.io.*;
import java.util.*;

public class Main {
    static int T, N;
    static boolean[] isPrime;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        isPrime = new boolean[1000001];
        Arrays.fill(isPrime, true);

        isPrime[0] = false;
        isPrime[1] = false;

        for (int i = 2; i <= 1000000; i++) {
            if (isPrime[i]) {
                for (int j = 2; i * j <= 1000000; j++) {
                    isPrime[i * j] = false;
                }
            }
        }

        T = Integer.parseInt(br.readLine());
        while (T-- > 0) {
            N = Integer.parseInt(br.readLine());

            int count = 0;
            for (int i = 2; i <= N / 2; i++) {
                if (isPrime[i] && isPrime[N - i]) count++;
            }

            sb.append(count).append("\n");
        }

        System.out.println(sb);
    }
}