import java.io.*;
import java.util.*;

public class Main {
    static int N, M;
    static int[][] rectangle;

    static boolean isSquare(int length) {
        for (int i = 0; i <= N - length; i++) {
            for (int j = 0; j <= M - length; j++) {
                if (rectangle[i][j] == rectangle[i + length - 1][j]
                        && rectangle[i][j] == rectangle[i][j + length - 1]
                        && rectangle[i][j] == rectangle[i + length - 1][j + length - 1])
                    return true;
            }
        }

        return false;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        rectangle = new int[N][M];

        for (int i = 0; i < N; i++) {
            String line = br.readLine();
            for (int j = 0; j < M; j++) {
                rectangle[i][j] = line.charAt(j) - '0';
            }
        }

        int length = Math.min(N, M);
        while (!isSquare(length)) {
            length--;
        }

        System.out.println(length * length);
    }
}