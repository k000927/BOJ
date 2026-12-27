import java.io.*;
import java.util.*;

public class Main {
    static Deque<Integer> deque = new ArrayDeque<>();
    static StringBuilder ans = new StringBuilder();

    static int N;

    static void addFirst(int x) {
        deque.addFirst(x);
    }

    static void addLast(int x) {
        deque.addLast(x);
    }

    static void removeFirst() {
        if (deque.isEmpty()) ans.append(-1).append('\n');
        else ans.append(deque.removeFirst()).append('\n');
    }

    static void removeLast() {
        if (deque.isEmpty()) ans.append(-1).append('\n');
        else ans.append(deque.removeLast()).append('\n');
    }

    static void getSize() {
        ans.append(deque.size()).append('\n');
    }

    static void isEmpty() {
        if (deque.isEmpty()) ans.append(1).append('\n');
        else ans.append(0).append('\n');
    }

    static void getFirst() {
        if (deque.isEmpty()) ans.append(-1).append('\n');
        else ans.append(deque.peekFirst()).append('\n');
    }

    static void getLast() {
        if (deque.isEmpty()) ans.append(-1).append('\n');
        else ans.append(deque.peekLast()).append('\n');
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());
        while (N-- > 0) {
            st = new StringTokenizer(br.readLine());

            int op = Integer.parseInt(st.nextToken());

            switch(op) {
                case 1 -> addFirst(Integer.parseInt(st.nextToken()));
                case 2 -> addLast(Integer.parseInt(st.nextToken()));
                case 3 -> removeFirst();
                case 4 -> removeLast();
                case 5 -> getSize();
                case 6 -> isEmpty();
                case 7 -> getFirst();
                case 8 -> getLast();
            }
        }

        System.out.println(ans.toString());
    }
}