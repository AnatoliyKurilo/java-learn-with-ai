package org.example.lesson_3;

public record Order(long id, String customer, OrderStatus status) {
    public Order{
        if (id <= 0){
            throw new IllegalArgumentException("id must be > 0");
        }
        if (customer == null || customer.isBlank()){
            throw new IllegalArgumentException("customer must not be blank");
        }
        if (status == null){
            throw new IllegalArgumentException("status must not be null");
        }
    }
}
