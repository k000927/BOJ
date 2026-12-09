import java.io.*;
import java.util.*;

public class Main {
    static int N, M, K, i, j, x, y;
    static int[][] sum;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        sum = new int[N + 1][M + 1];

        for (int p = 1; p <= N; p++) {
            st = new StringTokenizer(br.readLine());
            for (int q = 1; q <= M; q++) {
                int temp = Integer.parseInt(st.nextToken());
                sum[p][q] = sum[p-1][q] + sum[p][q-1] - sum[p-1][q-1] + temp;
            }
        }

        K = Integer.parseInt(br.readLine());
        for (int k = 0; k < K; k++) {
            st = new StringTokenizer(br.readLine());

            i = Integer.parseInt(st.nextToken());
            j = Integer.parseInt(st.nextToken());
            x = Integer.parseInt(st.nextToken());
            y = Integer.parseInt(st.nextToken());

            System.out.println(sum[x][y] - sum[i-1][y] - sum[x][j-1] + sum[i-1][j-1]);
        }
    }
}