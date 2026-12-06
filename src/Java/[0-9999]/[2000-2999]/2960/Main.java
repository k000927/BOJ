import java.io.*;
import java.util.*;

public class Main {
    static int N, K, count = 0;
    static boolean[] isPrime;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        isPrime = new boolean[N + 1];
        Arrays.fill(isPrime, true);

        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i <= N; i++) {
            if (!isPrime[i]) continue;
            for (int j = i ; j <= N; j += i) {
                if (!isPrime[j]) continue;

                if (++count == K) {
                    System.out.println(j);
                    System.exit(0);
                }

                isPrime[j] = false;
            }
        }
    }
}