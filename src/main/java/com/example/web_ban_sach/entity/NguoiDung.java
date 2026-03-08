package com.example.web_ban_sach.entity;

import java.util.List;
import lombok.Data;

@Data
public class NguoiDung {
    private int maNguoiDung;
    private String hoDem;
    private String ten;
    private String tenDangNhap;
    private String matKhau;
    private String gioiTinh;
    private String email;
    private String soDienThoai;
    private String diaChiMuaHang;
    private String diaChiGiaoHang;

    private List<SuDanhGia> danhSachSuDanhGia;
    private List<SachYeuThich>  danhSachSachYeuThich;
    private List<Quyen> danhSachQuyen;

//    private List<GioHang> danhSachGioHang;
    private List<DonHang> donHang;

}
