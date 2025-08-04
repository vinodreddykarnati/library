package Books;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Books> books = new ArrayList<>();

    public void addBook(Books book) {

        books.add(book);
    }

    public List<Books> getBooks() {

        return books;
    }

    public Books findBookByTitle(String title) {
        for (Books book : books) {
            if (book.getName().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }
}
