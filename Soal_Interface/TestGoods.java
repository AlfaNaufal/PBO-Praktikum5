public class TestGoods {
    public static void main(String[] args) {
        Food food1 = new Food("Roti", 10000, "2025-12-31");
        Toy toy1 = new Toy("Robot", 50000, 7);
        Book book1 = new Book("Java OOP", 75000, "James Gosling");

        System.out.println(food1);
        System.out.println("Tax = " + food1.calculateTax());

        System.out.println(toy1);
        System.out.println("Tax = " + toy1.calculateTax());

        System.out.println(book1);
        System.out.println("Tax = " + book1.calculateTax());
    }
}
