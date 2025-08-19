package com.example.tuannaph52845;

public class SanPhamService {
    public void updateGia(SanPham sp, float newGia){
        if(newGia < 1_000_000 || newGia > 5_000_000){
            throw new IllegalArgumentException("Gia phai tu 1tr đen 5tr");
        }
        sp.setGia(newGia);
    }

}
