package org.example.lesson_2_collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class PhoneBook {

    private Map <String,String> contacts = new HashMap<>();

    public boolean add(String name, String phone){
        name = requireText(name,"name");
        phone = requireText(phone, "phone");
        boolean isExist = contacts.containsKey(name);
        contacts.merge(name,phone,(oldValue,newValue) -> newValue);
        return isExist;
    }

    public Optional<String> find(String name) {
        name = name.trim();
        if (contacts.containsKey(name)){
            return Optional.ofNullable(contacts.get(name));
        }else {
            return Optional.empty();
        }
    }

    public boolean remove(String name){
        name = name.trim();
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
