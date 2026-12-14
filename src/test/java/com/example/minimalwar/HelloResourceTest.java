package com.example.minimalwar;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class HelloResourceTest {

    private final HelloResource resource = new HelloResource();

    @Test
    public void greetsGivenName() {
        assertEquals("Hello, EAP!", resource.hello("EAP").message());
    }
}
