package org.example.lesson_1;

public class Book {
    private final String title;
    private final String author;
    private final int pages;
    private boolean read = false;



    public Book(String title, String  author, int pages){

        this.title = requireText(title, "title");


        this.author = requireText(author, "author");

        if (pages<=0){
            throw new IllegalArgumentException("wrong number pages");
        }
        this.pages = pages;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value.trim();
    }

    public void markRead(){
        read = true;
    }
    public boolean isRead(){
        return read;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }
}
