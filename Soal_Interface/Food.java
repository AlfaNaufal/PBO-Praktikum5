public class Food extends Goods implements Taxable {
    private String expiredDate;

    public Food(String description, double price, String expiredDate) {
        super(description, price);
        this.expiredDate = expiredDate;
    }

    public String getExpiredDate() { return expiredDate; }
    public void setExpiredDate(String expiredDate) { this.expiredDate = expiredDate; }

    @Override
    public double calculateTax() {
        return getPrice() * taxRate;
    }

    @Override
    public String toString() {
        return "Food[" + super.toString() + ", expiredDate=" + expiredDate + "]";
    }
}
