package com.example.web_ban_sach.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="chi_tiet_don_hang")
public class ChiTietDonHang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ma_chi_tiet_don_hang")
    private long maChiTietDonHang;

    @Column(name = "so_luong")
    private int soLuong;

    @Column(name = "gia_ban")
    private double giaBan;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name = "ma_sach", nullable = false) // nullable = false : phải biết chi tiết đơn hàng cho quyển nào
    private Sach sach;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name = "ma_don_hang", nullable = false) // nullable = false : phải biết chi tiết đơn hàng cho đơn hàng nào
    private DonHang donHang;
}
