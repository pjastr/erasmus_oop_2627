package w8.comparing;

import java.util.Arrays;

class Book {                                     // does NOT implement Comparable
    private final String title;

    Book(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }
}

public class UnsortableDemo {
    public static void main(String[] args) {
        String[] words = {"pear", "apple", "fig"};
        Arrays.sort(words);                      // String is Comparable
        System.out.println(Arrays.toString(words));   // [apple, fig, pear]

        Book[] books = {new Book("Java"), new Book("C++")};
        Arrays.sort(books);                      // compiles, but at runtime:
    }                                            // ClassCastException: Book cannot
}                                                // be cast to Comparable
