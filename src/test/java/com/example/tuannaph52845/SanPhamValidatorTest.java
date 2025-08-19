package com.example.tuannaph52845;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamValidatorTest {
    
    @Test
    public void maTonTai() {
        List<String> danhsach = Arrays.asList("A01", "A02");
        assertEquals(SanPhamValidator.MaTonTai("A01", danhsach), true);

    }

    @Test
    public void maKHTonTai() {
        List<String> danhsach = Arrays.asList("A01", "A02");
        assertEquals(SanPhamValidator.MaTonTai("A099", danhsach), false);
    }

}