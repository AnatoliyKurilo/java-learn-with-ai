package org.example.lesson_2_collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class PhoneBook {

    private final Map <String,String> contacts = new HashMap<>();

    public boolean add(String name, String phone){
        name = requireText(name,"name");
        phone = requireText(phone, "phone");
        return contacts.put(name,phone) != null;
    }

    public Optional<String> find(String name) {
        name = requireText(name,"name");
        return Optional.ofNullable(contacts.get(name));
    }

    public boolean remove(String name){
        name = requireText(name,"name");
        String r = contacts.remove(name);
        return r != null;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value.trim();
    }
}
