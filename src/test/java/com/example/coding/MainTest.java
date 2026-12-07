package com.example.coding;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {
    @Test
    void testGreet() {
        assertEquals("Hello, World!", Main.greet("World"));
    }
}
