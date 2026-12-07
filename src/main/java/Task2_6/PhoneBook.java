package Task2_6;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;

public class PhoneBook {

    private Map<String, List<String>> contacts = new HashMap<>();

    public void add(String surname, String phone) {
        if (!contacts.containsKey(surname)) {
            contacts.put(surname, new ArrayList<>());
        }
        contacts.get(surname).add(phone);
    }

    public void get(String surname) {
        if (contacts.containsKey(surname)) {
            System.out.println(surname + ": " + contacts.get(surname));
        } else {
            System.out.println("Фамилия не найдена: " + surname);
        }
    }
}