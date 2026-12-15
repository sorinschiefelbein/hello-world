package edu.example.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloWorldTest {

    @Test
    void greetsTheWorld() {
        assertEquals("Hello, World!", HelloWorld.greet("World"));
    }

    @Test
    void greetsByName() {
        assertEquals("Hello, Ada!", HelloWorld.greet("Ada"));
    }
}
