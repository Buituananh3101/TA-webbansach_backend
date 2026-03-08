package com.example.web_ban_sach.entity;

import java.util.List;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class TheLoai {
    private int maTheLoai;
    private String tenTheLoai;
    List<Sach> danhSachQuyenSach;
}
