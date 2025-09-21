public class Book extends Goods implements Taxable {
    private String author;

    public Book(String description, double price, String author) {
        super(description, price);
        this.author = author;
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    @Override
    public double calculateTax() {
        return getPrice() * taxRate;
    }

    @Override
    public String toString() {
        return "Book[" + super.toString() + ", author=" + author + "]";
    }
}
