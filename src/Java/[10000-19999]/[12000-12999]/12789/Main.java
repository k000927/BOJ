
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int[] stack = new int[N];
        int top = -1;
        int next = 1;

        for (int i = 0; i < N; i++) {
            stack[++top] = arr[i];

            while (top >= 0 && stack[top] == next) {
                top--;
                next++;
            }
        }

        System.out.println(next == N + 1 ? "Nice" : "Sad");
    }
}
