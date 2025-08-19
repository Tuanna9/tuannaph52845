package com.example.tuannaph52845;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class chanleTest {
    @Test
    public void testSo0() {
        assertTrue(chanle.cl(0));
    }

    @Test
    public void testSoDuongChan() {
        assertTrue(chanle.cl(4));
    }

    @Test
    public void testSoDuongLe() {
        assertFalse(chanle.cl(5));
    }

    @Test
    public void testSoAmChan() {
        assertTrue(chanle.cl(-6));
    }

    @Test
    public void testSoAmLe() {
        assertFalse(chanle.cl(-7));
    }



}