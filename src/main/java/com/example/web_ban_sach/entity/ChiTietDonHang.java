package com.example.web_ban_sach.entity;

import lombok.Data;

@Data
public class ChiTietDonHang {
    private long maChiTietGioHang;
    private Sach sach;
    private int soLuong;
    private double giaBan;
    private DonHang donHang;
}
