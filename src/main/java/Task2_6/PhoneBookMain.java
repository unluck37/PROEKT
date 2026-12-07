package Task2_6;

public class PhoneBookMain {

    public static void main(String[] args) {

        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Иванов", "89001234567");
        phoneBook.add("Петров", "89002345678");
        phoneBook.add("Иванов", "89003456789");
        phoneBook.add("Сидоров", "89004567890");
        phoneBook.add("Иванов", "89005678901");
        phoneBook.get("Иванов");
        phoneBook.get("Петров");
        phoneBook.get("Сидоров");
        phoneBook.get("Смирнов");
    }
}