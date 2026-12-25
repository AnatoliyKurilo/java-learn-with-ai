package org.example.lesson_3;

import java.util.Optional;

public class OrderService {
    public Optional<Order> find(long id){
        if (id == 1){
            return Optional.of(new Order(1,"Jack",OrderStatus.PAID));
        }
        return Optional.empty();
    }
}
