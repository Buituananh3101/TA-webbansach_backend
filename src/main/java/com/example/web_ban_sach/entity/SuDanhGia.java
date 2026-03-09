package com.example.web_ban_sach.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="su_danh_gia")
public class SuDanhGia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ma_danh_gia")
    private long maDanhGia;

    @Column(name = "diem_xep_hang")
    private float diemXepHang;

    @Column(name = "nhan_xet") // columnDefinition = "TEXT"
    private String nhanXet;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH}) // Delete : xóa sự đánh giá --> ko xóa sách
    @JoinColumn(name = "ma_sach", nullable = false) // nullable = false : phải biết đánh giá cho quyển nào
    private Sach sach;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name = "ma_nguoi_dung", nullable = false) // nullable = false : phải biết ai đánh giá
    private NguoiDung nguoiDung;
}
