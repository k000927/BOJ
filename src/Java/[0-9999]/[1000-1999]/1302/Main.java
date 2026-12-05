import java.io.*;
import java.util.*;

public class Main {
    static int N;
    static Map<String, Integer> library;

    static class Book implements Comparable<Book> {
        String title;
        int count;

        Book(String title, int count) {
            this.title = title;
            this.count = count;
        }

        @Override
        public int compareTo(Book o) {
            if (count != o.count) return Integer.compare(count, o.count);
            return o.title.compareTo(title);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        library = new HashMap<>();
        for (int i = 0; i < N; i++) {
            String title = br.readLine();
            library.put(title, library.getOrDefault(title, 0) + 1);
        }

        Book topBook = new Book("z", -1);
        for (String title : library.keySet()) {
            Book curBook = new Book(title, library.get(title));
            if(curBook.compareTo(topBook) > 0) topBook = curBook;
        }

        System.out.println(topBook.title);
    }
}