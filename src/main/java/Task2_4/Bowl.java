package Task2_4;

public class Bowl {
    private int food;

    public Bowl(int food) {
        if (food >= 0) {
            this.food = food;
        } else {
            this.food = 0;
        }
    }
    void addFood(int amount) {
        if (amount > 0) {
            this.food += amount;
        }
    }
    boolean takeFood(int amount) {
        if (amount > 0 && food >= amount) {
            this.food -= amount;
            return true;
        }
        return false;
    }
    int getFood() {
        return food;
    }
    public static void main(String[] args) {
    }
}