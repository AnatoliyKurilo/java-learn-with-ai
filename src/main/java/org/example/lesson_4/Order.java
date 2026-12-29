package org.example.lesson_4;

import org.example.lesson_3.OrderStatus;

import java.time.LocalDate;

public record Order(
        long id,
        String customer,
        OrderStatus status,
        LocalDate createdAt){}
