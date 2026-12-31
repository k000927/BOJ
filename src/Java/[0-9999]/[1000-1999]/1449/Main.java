import java.util.*;
import java.lang.*;
import java.io.*;

class Main {
    static int N, L;
    static int[] holes;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        L = Integer.parseInt(st.nextToken());

        holes = new int[N];
        st = new StringTokenizer(br.readLine());

        for(int i = 0; i < N; i++) {
            holes[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(holes);

        int ans = 0;
        double tapeStarted = 0;

        for(int i = 0; i < N; i++) {
            if(tapeStarted == 0 || holes[i] + 0.5 > tapeStarted + L) {
                tapeStarted = holes[i] - 0.5;
                ans++;
            }
        }

        System.out.println(ans);
    }
}
