import java.io.*;
import java.util.*;

public class Main {
    static int N;
    static Deque<Integer> deque;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder ans = new StringBuilder();

        N = Integer.parseInt(br.readLine());

        deque = new ArrayDeque<>();
        for (int i = 1; i <= N; i++) {
            deque.add(i);
        }

        while(deque.size() > 1) {
            ans.append(deque.removeFirst()).append(' ');
            deque.addLast(deque.removeFirst());
        }

        ans.append(deque.removeFirst()).append(' ');

        System.out.println(ans);
    }
}