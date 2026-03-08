package com.example.web_ban_sach.entity;

import java.util.Date;
import java.util.List;
import lombok.Data;

@Data
public class DonHang {
    private int maGDonHang;
    private Date ngayTao;

    private String diaChiMuaHang;
    private String diaChiNhanHang;

    private double tongTienSanPham;
    private double chiPhiGiaoHang;
    private double chiPhiThanhToan;

    private List<ChiTietDonHang> danhSachChiTietDonHang;
    private NguoiDung nguoiDung;

    private HinhThucThanhToan hinhThucThanhToan;
    private HinhThucGiaoHang hinhThucGiaoHang;

}
