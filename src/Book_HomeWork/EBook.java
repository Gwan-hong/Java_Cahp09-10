package Book_HomeWork;



import java.util.Objects;

public class EBook extends Book {
    private double fileSizeMB;

    public EBook(String title, String author, int pages, double fileSizeMB) {
        super(title, author, pages);
        this.fileSizeMB = fileSizeMB;
    }

    public double getFileSizeMB() { return fileSizeMB; }
    public void setFileSizeMB(double fileSizeMB) { this.fileSizeMB = fileSizeMB; }

    @Override
    public String getInfo() {
        return super.getInfo() + " [전자책]\n  └ 파일 크기: " + fileSizeMB + "MB";
    }

    @Override
    public String toString() {
        return getInfo();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        EBook eBook = (EBook) o;
        return Double.compare(eBook.fileSizeMB, fileSizeMB) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fileSizeMB);
    }
}

