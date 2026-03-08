package com.example.web_ban_sach.entity;


import java.util.List;
import lombok.Data;

@Data
public class Sach {
    private int maSach;
    private String tenSach;
    private String tenTacGia;
    private String ISBN; //Mã số xuát bản
    private String moTa;
    private double giaNiemYet;
    private double giaBan;
    private int soLuong;

    private List<TheLoai> danhSachTheLoai;
    private List<HinhAnh> danhSachHinhAnh;
    private List<SuDanhGia> danhSachSuDanhGia;
    private List<ChiTietDonHang> danhSachChiTietDonHang;
//    private List<ChiTietGioHang> danhSachChiTietGioHang;
    private List<SachYeuThich> danhSachSachYeuThich;
    private double trungBinhXepHang;
}
