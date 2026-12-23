package com.example.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class MainTest {
    @Test
    void appClassExists() {
        assertNotNull(new Main());
    }
}