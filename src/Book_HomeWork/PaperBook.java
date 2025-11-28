package Book_HomeWork;


import java.util.Objects;

public class PaperBook extends Book {
    private String isbn;

    public PaperBook(String title, String author, int pages, String isbn) {
        super(title, author, pages);
        this.isbn = isbn;
    }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    @Override
    public String getInfo() {
        return super.getInfo() + " [종이책]\n  └ ISBN: " + isbn;
    }

    @Override
    public String toString() {
        return getInfo();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        PaperBook that = (PaperBook) o;
        return Objects.equals(isbn, that.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), isbn);
    }
}
