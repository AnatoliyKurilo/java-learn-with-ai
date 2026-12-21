package org.example.lesson_1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BookTest {
    @Test
    void trimsTitle() {
        var book = new Book("  Learn Java  ", "aasd",100);
        assertEquals("Learn Java", book.getTitle());

    }
    @Test
    void startsNotDone() {
        var book = new Book("  Learn Java  ", "aasd",100);
        assertFalse(book.isRead());

    }
    @Test
    void blankTitle() {
        assertThrows(IllegalArgumentException.class, () -> new Book("    ", "aasd",100));
    }
    @Test
    void nullTitle(){
        assertThrows(IllegalArgumentException.class, () -> new Book(null, "aasd",100));
    }
    @Test
    void blankAuthor() {
        assertThrows(IllegalArgumentException.class, () -> new Book("  Learn Java  ", "",100));
    }
    @Test
    void nullAuthor(){
        assertThrows(IllegalArgumentException.class, () -> new Book("  Learn Java  ", null,100));
    }



    @Test
    void markDoneChangesState() {
        var book = new Book("  Learn Java  ", "aasd",100);
        book.markRead();
        assertTrue(book.isRead());
    }

    @Test
    void negativePagesThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Book("  Learn Java  ", "aasd",-100));
    }
    @Test
    void zeroPagesThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Book("  Learn Java  ", "aasd",0));
    }
}
