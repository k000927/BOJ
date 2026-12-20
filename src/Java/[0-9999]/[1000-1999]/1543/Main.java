import java.io.*;

public class Main {
    static String docs, line;
    static int ans;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        docs = br.readLine();
        line = br.readLine();

        int docsIndex = 0, lineIndex = 0, tempIndex = 0;

        while (docsIndex < docs.length()) {
            tempIndex = docsIndex;
            for (lineIndex = 0; lineIndex < line.length(); lineIndex++, tempIndex++) {
                if (tempIndex == docs.length()) break;
                if (docs.charAt(tempIndex) != line.charAt(lineIndex)) break;
            }

            docsIndex++;
            if (lineIndex == line.length()) {
                ans++;
                docsIndex += (line.length() - 1);
            }
        }

        System.out.println(ans);

    }
}