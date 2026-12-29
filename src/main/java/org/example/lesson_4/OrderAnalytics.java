package org.example.lesson_4;

import org.example.lesson_3.OrderStatus;

import java.util.*;
import java.util.stream.Collectors;

public class OrderAnalytics {
    public static List<Long> paidOrderIds(List<Order> orders){
        return orders.stream()
                .filter(o -> o.status() == OrderStatus.PAID)
                .sorted(Comparator.comparing(Order::createdAt))
                .map(Order::id).toList();
    }
    public static Map<OrderStatus, Long> countByStatus(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(Order::status,Collectors.counting()));
    }
    public static Optional<Order> oldestOrder(List<Order> orders){
        return orders.stream().min(Comparator.comparing(Order::createdAt));
    }
}
