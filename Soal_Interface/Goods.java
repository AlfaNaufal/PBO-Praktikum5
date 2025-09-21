public class Goods {
    private String desrciption;
    private double price;

    public Goods(String desrciption, double price) {
        this.desrciption = desrciption;
        this.price = price;
    }

    public String getName() { return desrciption; }
    public void setName(String desrciption) { this.desrciption = desrciption; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() { //Display
        return "desrciption=" + desrciption + ", price=" + price;
    }
}
