package com.devops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    App app = new App();

    @Test
    public void testAddition() {
        assertEquals(50, app.add(10, 20));
    }

    @Test
    public void testSubtraction() {
        assertEquals(10, app.subtract(20, 10));
    }

    @Test
    public void testMultiplication() {
        assertEquals(100, app.multiply(10, 10));
    }
}
