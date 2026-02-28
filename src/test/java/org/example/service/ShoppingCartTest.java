package org.example.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    @Test
    void testCartTotal() {

        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Laptop", 50000);
        cart.addItem("Mouse", 1000);

        assertEquals(51000, cart.getTotalPrice());
    }

    @Test
    void testRemoveItem() {

        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Laptop", 50000);
        cart.removeItem("Laptop");

        assertEquals(0, cart.getTotalPrice());
    }
}