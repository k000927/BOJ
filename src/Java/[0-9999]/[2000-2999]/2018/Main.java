import java.io.*;
import java.util.*;

public class Main {
    static int N;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());

        int left = 0, right = 1, sum = 1, count = 0;

        while (left <= right) {
            if (sum == N) {
                count++;
                sum += ++right;
            } else if (sum < N) {
                sum += ++right;
            } else {
                sum -= left++;
            }
        }

        System.out.println(count);
    }
}