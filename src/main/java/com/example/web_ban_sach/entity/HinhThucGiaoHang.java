package com.example.web_ban_sach.entity;

import java.util.List;
import lombok.Data;

@Data
public class HinhThucGiaoHang {
    private int maHinhThucGiaoHang;
    private String tenHinhThucGiaoHang;
    private String moTa;
    private double chiPhiGiaoHang;
    private List<DonHang> danhSachDonHang;
}
