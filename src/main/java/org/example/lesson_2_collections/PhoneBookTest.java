package org.example.lesson_2_collections;


import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class PhoneBookTest {
    @Test
    void addValue(){
        var phoneBook = new PhoneBook();
        assertFalse(phoneBook.add("Adam", "123456"));
        assertEquals("123456",phoneBook.find("Adam").orElseThrow());
    }
    @Test
    void addWrongValue(){
        var phoneBook = new PhoneBook();
        assertThrows(IllegalArgumentException.class, () -> phoneBook.add(" ", "123456"));
        assertThrows(IllegalArgumentException.class, () -> phoneBook.add("Adam", ""));
        assertThrows(IllegalArgumentException.class, () -> phoneBook.add(null, "123456"));
        assertThrows(IllegalArgumentException.class, () -> phoneBook.add("Adam", null));

    }
    @Test
    void addExistingValue(){
        var phoneBook = new PhoneBook();
        assertFalse(phoneBook.add("Adam", "123456"));
        assertTrue(phoneBook.add("Adam", "654321"));
        assertEquals("654321", phoneBook.find("Adam").orElseThrow());
    }
    @Test
    void findNullThrows(){
        var phoneBook = new PhoneBook();
        assertFalse(phoneBook.add("Adam", "123456"));
        Optional<String> o = Optional.empty();
        assertEquals(o, phoneBook.find("Joe"));
        assertThrows(IllegalArgumentException.class, () -> phoneBook.find(null));
    }
    @Test
    void findBlankThrows(){
        var phoneBook = new PhoneBook();
        assertFalse(phoneBook.add("Adam", "123456"));
        Optional<String> o = Optional.empty();
        assertEquals(o, phoneBook.find("Joe"));
        assertThrows(IllegalArgumentException.class, () -> phoneBook.find(""));
    }
    @Test
    void removeValue(){
        var phoneBook = new PhoneBook();
        assertFalse(phoneBook.add("Adam", "123456"));
        assertTrue(phoneBook.remove("Adam"));
        assertThrows(IllegalArgumentException.class, () -> phoneBook.remove(null));
        assertTrue(phoneBook.find("Adam").isEmpty());
    }
}
