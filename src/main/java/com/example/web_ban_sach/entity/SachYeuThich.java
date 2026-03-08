package com.example.web_ban_sach.entity;
import lombok.Data;

@Data
public class SachYeuThich {
    private int maSachYeuThich;
    private NguoiDung nguoiDung;
    private Sach sach;
}
