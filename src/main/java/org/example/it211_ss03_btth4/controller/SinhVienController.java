package org.example.it211_ss03_btth4.controller;

import org.example.it211_ss03_btth4.model.SinhVien;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class SinhVienController {

    @GetMapping(
            value = "/sinhvien",
            produces = {
                    "application/json",
                    "application/xml"
            }
    )
    public List<SinhVien> getSinhVien() {

        List<SinhVien> danhSach = new ArrayList<>();

        danhSach.add(new SinhVien("SV001", "Nguyen Van A", 8.5));
        danhSach.add(new SinhVien("SV002", "Tran Thi B", 7.8));
        danhSach.add(new SinhVien("SV003", "Le Van C", 9.1));

        return danhSach;
    }
}
