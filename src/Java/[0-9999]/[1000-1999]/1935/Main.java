import java.util.*;
import java.lang.*;
import java.io.*;

class Main {
    static int N;
    static double[] alpha;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        alpha = new double[26];
        
        String line = br.readLine();

        for (int i = 0; i<N; i++) {
            double num = Double.parseDouble(br.readLine());
            alpha[i] = num;
        }

        Stack<Double> stack = new Stack<>();
        stack.push(alpha[line.charAt(0) - 'A']);
        
        for (int i = 1; i < line.length(); i++) {
            char c = line.charAt(i);
            if(c >= 'A' && c <= 'Z') stack.push(alpha[c -'A']);
            else {
                double b = stack.pop();
                double a = stack.pop();

                if(c == '+') stack.push(a+b);
                else if(c == '-') stack.push(a-b);
                else if(c == '/') stack.push(a/b);
                else stack.push(a*b);
            }
        }

        System.out.printf("%.2f\n", stack.pop());
    }
}
