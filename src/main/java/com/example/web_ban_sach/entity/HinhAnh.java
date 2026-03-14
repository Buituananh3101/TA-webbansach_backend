package com.example.web_ban_sach.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "hinh_anh")
public class HinhAnh {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ma_hinh_anh")
    private int maHinhAnh;

    @Column(name = "ten_hinh_anh", length = 256)
    private String tenHinAnh;

    @Column(name = "la_icon") //tiny int
    private boolean laIcon;

    @Column(name = "duong_dan")
    private String duongDan;


    @Column(name = "du_lieu_anh", columnDefinition = "LONGTEXT") // columnDefinition = "LONGTEXT" : Lưu ảnh nặng BASE 64
    @Lob
    private String duLieuAnh;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH}) // Xóa ảnh --> ko chắc xóa sách
    @JoinColumn(name = "ma_sach", nullable = false) // nullable = false : ảnh đó bắt buộc phải thuộc 1 quyển sách
    private Sach sach;
}
