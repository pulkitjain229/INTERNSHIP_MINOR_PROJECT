public class LibraryTransaction {
    private int id;
    private String bookTitle;
    private String memberName;
    private String issueDate;
    private String returnDate;
    private String status;

    public LibraryTransaction(int id, String bookTitle, String memberName, String issueDate, String returnDate, String status) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.memberName = memberName;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public String getStatus() {
        return status;
    }
}
