package Books;

public class Books {
    private int book_id;
    private String book_title;
    private String book_author;

    public Books(int book_id, String book_title, String book_author) {
        this.book_id = book_id;
        this.book_title = book_title;
        this.book_author = book_author;
    }

    public String getName() {

        return book_title;
    }

    public String getAuthor() {

        return book_author;
    }

    public int getId() {

        return book_id;
    }

    @Override
    public String toString() {
        return "Book ID: " + book_id + ", Title: \"" + book_title + "\", Author: " + book_author;
    }
}
