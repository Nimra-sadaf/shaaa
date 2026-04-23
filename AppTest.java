package com.google;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AppTest {

    App app = new App();

    @Test
    void testAdd() {
        assertEquals(10, app.add(2, 3));
    }

    @Test
    void testSubtract() {
        assertEquals(1, app.subtract(3, 2));
    }

    @Test
    void testMultiply() {
        assertEquals(6, app.multiply(2, 3));
    }

    @Test
    void testDivide() {
        assertEquals(2, app.divide(6, 3));
    }

    @Test
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> app.divide(5, 0));
    }
}
