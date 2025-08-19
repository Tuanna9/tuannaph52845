package com.example.tuannaph52845;

import java.util.List;

public class SanPhamValidator {
    public static boolean MaTonTai(String ma, List<String> danhsachMa){
        return danhsachMa.contains(ma);
    }
}
