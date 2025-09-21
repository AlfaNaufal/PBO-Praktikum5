public class Toy extends Goods implements Taxable {
    private int minAge;

    public Toy(String name, double price, int minAge) {
        super(name, price);
        this.minAge = minAge;
    }

    public int getMinAge() { return minAge; }
    public void setMinAge(int minAge) { this.minAge = minAge; }

    @Override
    public double calculateTax() {
        return getPrice() * taxRate;
    }

    @Override
    public String toString() {
        return "Toy[" + super.toString() + ", minAge=" + minAge + "]";
    }
}
