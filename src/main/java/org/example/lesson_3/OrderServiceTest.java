package org.example.lesson_3;


import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class OrderServiceTest {
    @Test
    void findValue(){
        var service = new OrderService();
        var order = service.find(1).orElseThrow();
        assertEquals(1, order.id());
        assertEquals(OrderStatus.PAID, order.status());
        assertEquals("Jack", order.customer());
    }
    @Test
    void findWrongValue(){
        var service = new OrderService();
        assertTrue(service.find(10).isEmpty());
    }
    @Test
    void nullCustomer(){
        assertThrows(IllegalArgumentException.class, () -> new Order(2,null,OrderStatus.CANCELLED));
    }
    @Test
    void blankCustomer(){
        assertThrows(IllegalArgumentException.class, () -> new Order(2,"",OrderStatus.CANCELLED));
    }
    @Test
    void negativeId(){
        assertThrows(IllegalArgumentException.class, () -> new Order(-1,"Joe",OrderStatus.NEW));
    }
    @Test
    void nullStatus(){
        assertThrows(IllegalArgumentException.class, () -> new Order(61,"Joe",null));
    }
}
