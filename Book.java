public class Book {
    private String title;
    private String author;
    private int year;
    private String isbn;
    private boolean isAvailable;

    public Book(String title, String author, int year, String isbn) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isbn = isbn;
        this.isAvailable = true;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public String getIsbn() { return isbn; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        return title + " by " + author + " (" + year + ") - ISBN: " + isbn + (isAvailable ? " [Available]" : " [Checked Out]");
    }
}
