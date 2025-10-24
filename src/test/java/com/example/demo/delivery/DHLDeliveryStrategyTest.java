package com.example.demo.delivery;

import com.example.demo.order.Item;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class DHLDeliveryStrategyTest {

    @Test
    void testDeliver() {
        Delivery delivery = new DHLDeliveryStrategy();
        List<Item> items = List.of(
            new Item("Laptop", 1, 1200.0),
            new Item("Mouse", 1, 50.0)
        );
        String status = delivery.deliver(items);
        assertNotNull(status);
        assertEquals("Delivered via DHL.", status);
    }
}