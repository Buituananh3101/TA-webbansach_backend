package com.example.web_ban_sach.entity;
import lombok.Data;

@Data
public class HinhAnh {
    private int maHinhAnh;
    private String tenHinAnh;
    private boolean laIcon;
    private String duongDan;
    private String duLieuAnh;
    private Sach sach;// sách chứa hình ảnh này
}
