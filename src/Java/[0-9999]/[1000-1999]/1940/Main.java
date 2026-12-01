import java.io.*;
import java.util.*;

public class Main {
    static int N, M, count = 0;
    static Map<Integer, Integer> map = new HashMap<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        M = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            int temp = Integer.parseInt(st.nextToken());

            if(map.containsKey(M - temp)){
                map.put(M - temp, map.get(M - temp) - 1);
                count = count + 1;
                if(map.get(M - temp) == 0) map.remove(M - temp);
            }

            map.put(temp, map.getOrDefault(temp, 0) + 1);
        }

        System.out.println(count);
    }
}