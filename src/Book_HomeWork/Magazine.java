package Book_HomeWork;

import java.util.Objects;

public class Magazine extends Book {
    private int issueNo;

    public Magazine(String title, String author, int pages, int issueNo) {
        super(title, author, pages);
        this.issueNo = issueNo;
    }

    public int getIssueNo() { return issueNo; }
    public void setIssueNo(int issueNo) { this.issueNo = issueNo; }

    @Override
    public String getInfo() {
        return super.getInfo() + " [잡지]\n  └ 권(호)수: " + issueNo;
    }

    @Override
    public String toString() {
        return getInfo();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Magazine that = (Magazine) o;
        return issueNo == that.issueNo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), issueNo);
    }
}
