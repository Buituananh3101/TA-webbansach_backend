package com.example.web_ban_sach.entity;

import java.util.List;
import lombok.Data;

@Data
public class HinhThucThanhToan {
    private int maHinhThucThanhToan;
    private String tenHinhThucThanhToan;
    private String moTa;
    private double chiPhiThanhToan;
    private List<DonHang> danhSachDonHang;
}
