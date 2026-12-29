package org.example.lesson_4;

import org.example.lesson_3.OrderStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderAnalyticsTest {
    @Test
    void paidOrderIdsEmpty(){
        List<Order> orders = new ArrayList<>();
        List<Long> l = new ArrayList<>();
        assertEquals(OrderAnalytics.paidOrderIds(orders), l);
    }
    @Test
    void paidOrderIdsNormal(){
        List<Order> testOrders = new ArrayList<>();
        testOrders.add(new Order(1,"Jake", OrderStatus.PAID, LocalDate.ofYearDay(2010,10)));
        testOrders.add(new Order(2,"Alice", OrderStatus.PAID, LocalDate.ofYearDay(2011,10)));
        testOrders.add(new Order(3,"Nick", OrderStatus.PAID, LocalDate.ofYearDay(2009,10)));
        testOrders.add(new Order(4,"Sam", OrderStatus.PAID, LocalDate.ofYearDay(2012,10)));
        testOrders.add(new Order(5,"Josh", OrderStatus.PAID, LocalDate.ofYearDay(2015,10)));
        testOrders.add(new Order(6,"Bob", OrderStatus.PAID, LocalDate.ofYearDay(2013,10)));
        List<Long> targetOrders = new ArrayList<>();
        targetOrders.add(3L);
        targetOrders.add(1L);
        targetOrders.add(2L);
        targetOrders.add(4L);
        targetOrders.add(6L);
        targetOrders.add(5L);
        assertEquals(OrderAnalytics.paidOrderIds(testOrders), targetOrders);
    }
    @Test
    void paidOrderIdsNoMatches(){
        List<Order> testOrders = new ArrayList<>();
        testOrders.add(new Order(1,"Jake", OrderStatus.CANCELLED, LocalDate.ofYearDay(2010,10)));
        testOrders.add(new Order(2,"Alice", OrderStatus.CANCELLED, LocalDate.ofYearDay(2011,10)));
        testOrders.add(new Order(3,"Nick", OrderStatus.SHIPPED, LocalDate.ofYearDay(2009,10)));
        testOrders.add(new Order(4,"Sam", OrderStatus.CANCELLED, LocalDate.ofYearDay(2012,10)));
        testOrders.add(new Order(5,"Josh", OrderStatus.SHIPPED, LocalDate.ofYearDay(2015,10)));
        testOrders.add(new Order(6,"Bob", OrderStatus.SHIPPED, LocalDate.ofYearDay(2013,10)));
        List<Long> targetOrders = new ArrayList<>();
        assertEquals(OrderAnalytics.paidOrderIds(testOrders), targetOrders);
    }

    @Test
    void countByStatusEmpty(){
        List<Order> orders = new ArrayList<>();
        Map<OrderStatus, Long> l = new HashMap<>();
        assertEquals(OrderAnalytics.countByStatus(orders), l);
    }
    @Test
    void countByStatusNormal(){
        List<Order> testOrders = new ArrayList<>();
        testOrders.add(new Order(1,"Jake", OrderStatus.NEW, LocalDate.ofYearDay(2010,10)));
        testOrders.add(new Order(2,"Alice", OrderStatus.CANCELLED, LocalDate.ofYearDay(2011,10)));
        testOrders.add(new Order(3,"Nick", OrderStatus.SHIPPED, LocalDate.ofYearDay(2009,10)));
        testOrders.add(new Order(4,"Sam", OrderStatus.PAID, LocalDate.ofYearDay(2012,10)));
        testOrders.add(new Order(5,"Josh", OrderStatus.SHIPPED, LocalDate.ofYearDay(2015,10)));
        testOrders.add(new Order(6,"Bob", OrderStatus.SHIPPED, LocalDate.ofYearDay(2013,10)));
        Map<OrderStatus, Long> l = new HashMap<>();
        l.put(OrderStatus.NEW,1L);
        l.put(OrderStatus.PAID,1L);
        l.put(OrderStatus.SHIPPED,3L);
        l.put(OrderStatus.CANCELLED,1L);
        assertEquals(OrderAnalytics.countByStatus(testOrders), l);
    }

    @Test
    void oldestOrderEmpty(){
        List<Order> orders = new ArrayList<>();
        Optional<Order> l = Optional.empty();
        assertEquals(OrderAnalytics.oldestOrder(orders), l);
    }
    @Test
    void oldestOrderNormal(){
        List<Order> testOrders = new ArrayList<>();
        testOrders.add(new Order(1,"Jake", OrderStatus.PAID, LocalDate.ofYearDay(2010,10)));
        testOrders.add(new Order(2,"Alice", OrderStatus.PAID, LocalDate.ofYearDay(2011,10)));
        testOrders.add(new Order(3,"Nick", OrderStatus.PAID, LocalDate.ofYearDay(2009,10)));
        testOrders.add(new Order(4,"Sam", OrderStatus.PAID, LocalDate.ofYearDay(2012,10)));
        testOrders.add(new Order(5,"Josh", OrderStatus.PAID, LocalDate.ofYearDay(2015,10)));
        testOrders.add(new Order(6,"Bob", OrderStatus.PAID, LocalDate.ofYearDay(2013,10)));
        Optional<Order> l = Optional.of(new Order(3,"Nick", OrderStatus.PAID, LocalDate.ofYearDay(2009,10)));

        assertEquals(OrderAnalytics.oldestOrder(testOrders), l);
    }


}
