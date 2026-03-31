package com.example.web_ban_sach.entity;

import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "sach")
public class Sach {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ma_sach", length = 256)
    private int maSach;

    @Column(name = "ten_sach", length = 256)
    private String tenSach;

    @Column(name = "ten_tac_gia", length = 256)
    private String tenTacGia;

    @Column(name = "isbn", length = 256)
    private String ISBN;

    @Column(name = "mo_ta", columnDefinition = "TEXT")
    private String moTa;

    @Column(name = "thong-tin-chi-tiet", columnDefinition = "TEXT")
    private String thongTinChiTiet;

    @Column(name = "gia_niem_yet")
    private double giaNiemYet;

    @Column(name = "gia_ban")
    private double giaBan;

    @Column(name = "so_luong")
    private int soLuong;

    @Column(name = "trung_binh_xep_hang")
    private double trungBinhXepHang;

    @Column(name = "da_xoa")
    private Boolean daXoa; // 1 = del

    @Column(name = "danh_sach_the_loai")
    @ManyToMany(fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH,
            CascadeType.REFRESH }) // x Delete : xóa sách --> ko xóa thể loại
    @JoinTable(name = "sach_theloai", joinColumns = @JoinColumn(name = "ma_sach"), inverseJoinColumns = @JoinColumn(name = "ma_the_loai"))
    private List<TheLoai> danhSachTheLoai;

    @Column(name = "danh_sach_hinh_anh")
    @OneToMany(mappedBy = "sach", fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.DETACH, CascadeType.REFRESH, CascadeType.REMOVE }) // v Delete: xóa sách --> có xóa ảnh
    private List<HinhAnh> danhSachHinhAnh;

    @Column(name = "danh_sach_su_danh_gia")
    @OneToMany(mappedBy = "sach", fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.DETACH, CascadeType.REFRESH, CascadeType.REMOVE }) // v Delete: xóa sách --> có xóa đánh giá
    private List<SuDanhGia> danhSachSuDanhGia;

    @Column(name = "danh_sach_chi_tiet_don_hang")
    @OneToMany(mappedBy = "sach", fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.DETACH, CascadeType.REFRESH }) // x Delete: xóa sách --> ko xóa chi tiết đơn hàng : thống kê báo
                                                       // cáo đóng thuế sẽ sai
    private List<ChiTietDonHang> danhSachChiTietDonHang;

    // private List<ChiTietGioHang> danhSachChiTietGioHang;

    @Column(name = "danh_sach_sach_yeu_thich")
    @OneToMany(mappedBy = "sach", fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.DETACH, CascadeType.REFRESH, CascadeType.REMOVE }) // v Delete: xóa sách --> có xóa sách yêu
                                                                           // thích
    private List<SachYeuThich> danhSachSachYeuThich;

}
