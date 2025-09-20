package com.example.bai10;

import java.util.ArrayList;
import java.util.List;

public class QuanLy {
    private ArrayList<BienLai> ds123;

    public QuanLy() {
        ds123 = new ArrayList<>();
    }

    public void themBienLai123(BienLai bl123) {
        ds123.add(bl123);
    }

    public List<BienLai> getAll123() {
        return ds123;
    }
}
