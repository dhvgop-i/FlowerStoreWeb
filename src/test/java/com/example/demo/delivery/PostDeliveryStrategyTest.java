package com.example.demo.delivery;

import com.example.demo.order.Item;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PostDeliveryStrategyTest {

    @Test
    void testDeliver() {
        Delivery delivery = new PostDeliveryStrategy();
        List<Item> items = List.of(new Item("Test Item", 1, 10.0));
        String status = delivery.deliver(items);
        assertNotNull(status);
        assertEquals("Delivered via Post Office.", status);
    }
}