package com.example.web_ban_sach.entity;

import java.util.List;
import lombok.Data;

@Data
public class Quyen {
    private int maQuyen;
    private String tenQuyen;
    private List<NguoiDung> danhSachNguoiDung;

}
