package Task2_3;

public class Park {
    class Attraction {
        String name;
        String workingHours;
        double price;
        Attraction(String name, String workingHours, double price) {
            this.name = name;
            this.workingHours = workingHours;
            this.price = price;
        }
        void displayInfo(){
            System.out.println(this.name);
            System.out.println(this.workingHours);
            System.out.println(this.price);
        }
    }
}

