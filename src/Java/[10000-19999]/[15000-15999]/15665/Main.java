import java.io.*;
import java.util.*;

public class Main {
    static int N, M;
    static List<Integer> arr = new ArrayList<>();
    static StringBuilder ans = new StringBuilder();

    static void recursive(int[] c, int count) {
        if(count == M) {
            for (int c1 : c) {
                ans.append(c1).append(' ');
            }
            ans.append('\n');
        } else {
            for (Integer integer : arr) {
                c[count] = integer;
                recursive(c, count + 1);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            int temp = Integer.parseInt(st.nextToken());

            if (!arr.contains(temp)) {
                arr.add(temp);
            }
        }

        Collections.sort(arr);

        recursive(new int[M], 0);

        System.out.print(ans);
    }
}