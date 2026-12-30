import java.util.*;
import java.lang.*;
import java.io.*;


class Main {
    static int N;
    static boolean[] tournament;
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        tournament = new boolean[N+1];

        tournament[Integer.parseInt(st.nextToken())] = true;
        tournament[Integer.parseInt(st.nextToken())] = true;

        int round = 1;
        while((1 << (round-1)) <= N) {
            for(int index = 1; index <= N; index += (1 << round)) {
                int A = index;
                int B = index + (1 << (round-1));

                if(B > N) {
                    continue;
                }
                    
                else if(tournament[A] && tournament[B]){
                    System.out.println(round);
                    System.exit(0);
                }

                else {
                    tournament[A] |= tournament[B];
                }
            }

            round++;
        }

        System.out.println(-1);
    }
}
