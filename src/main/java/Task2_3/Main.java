package Task2_3;

public class Main {
    public static void main(String[] args) {
        Park park = new Park();
        Product[] productsArray = new Product[5];
        {
            productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Corp.", "Korea", 5599, true);
            productsArray[1] = new Product("Iphone 15 Plus", "12.05.2025", "Apple Corp.", "USA", 6100, true);
            productsArray[2] = new Product("Nokia 3310", "05.01.2000", "Nokia Corp", "Korea", 2100, false);
            productsArray[3] = new Product("Honor X5", "22.10.2024", "Honor Corp.", "China", 5000, true);
            productsArray[4] = new Product("Huawei", "15.12.2011", "Huawei Corp.", "Korea", 3400, true);
            for (int i=0; i<productsArray.length; i++){
                productsArray[i].displayInfo();
            }
        }
        Park.Attraction attraction = park.new Attraction("Колесо обозрения", "10:00-22:00", 20);
        attraction.displayInfo();
    }
}
