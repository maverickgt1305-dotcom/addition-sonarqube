package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AdditionTest {

    @Test
    public void testAddition() {
        Addition obj = new Addition();

        int result = obj.add(10, 20);

        assertEquals(30, result);
    }

    @Test
    public void testAdditionWithNegativeNumbers() {
        Addition obj = new Addition();

        int result = obj.add(-5, -10);

        assertEquals(-15, result);
    }

    @Test
    public void testAdditionWithZero() {
        Addition obj = new Addition();

        int result = obj.add(10, 0);

        assertEquals(10, result);
    }
}