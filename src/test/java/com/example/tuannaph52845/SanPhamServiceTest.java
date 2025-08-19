package com.example.tuannaph52845;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPham sp;
    private SanPhamService service;

    @BeforeEach
    public void setUp() {
        sp = new SanPham("A01", "DienThoai", 2, 3_000_000, 10,"DienTu");
        service = new SanPhamService();
    }

    @Test
    public void testUpdateGiaMin() {
        service.updateGia(sp,1_000_000);
        assertEquals(sp.getGia(), 1_000_000);
    }

    @Test
    public void testUpdateGiaTrongKhoang() {
        service.updateGia(sp,3_000_000);
        assertEquals(sp.getGia(), 3_000_000);
    }

    @Test
    public void testUpdateGiaMax() {
        service.updateGia(sp,5_000_000);
        assertEquals(sp.getGia(), 5_000_000);
    }

    @Test
    public void testUpdateGiaNhoHon1tr() {
        assertThrows(IllegalArgumentException.class, () ->
                 service.updateGia(sp,500_000));
    }

    @Test
    public void testUpdateGiaLonHon5tr() {
        assertThrows(IllegalArgumentException.class, () ->
                service.updateGia(sp,6_000_000));
    }
}