public abstract class Drink {
    private String id;
    private String name;
    private double price;

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public abstract double calculatePrice();

    public void displayInfo() {
        System.out.println("Ma: " + id);
        System.out.println("Tên: " + name);
        System.out.println("Giá: " + price);
    }

    protected double getPrice() {
        return price;
    }
}
