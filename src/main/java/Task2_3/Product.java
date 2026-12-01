package Task2_3;

public class Product {
    private String name;
    private String date;
    private String manufacturer;
    private String country;
    private double price;
    private boolean status;
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Date: " + date);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Country: " + country);
        System.out.println("Price: " + price);
        System.out.println("Status: " + status);
    }
    public Product(String name, String date, String manufacturer, String country, double price, boolean status) {
        this.name = name;
        this.date = date;
        this.manufacturer = manufacturer;
        this.country = country;
        this.price = price;
        this.status = status;
    }
}
