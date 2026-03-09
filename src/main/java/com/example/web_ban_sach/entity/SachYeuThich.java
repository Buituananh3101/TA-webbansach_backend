package com.example.web_ban_sach.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "sach_yeu_thich")
public class SachYeuThich {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ma_sach_yeu_thich")
    private int maSachYeuThich;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name = "ma_nguoi_dung", nullable = false) // nullable = false : phải biết ai yêu thích sách
    private NguoiDung nguoiDung;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name = "ma_sach", nullable = false) // nullable = false : phải biết yêu thích cho quyển nào
    private Sach sach;
}
