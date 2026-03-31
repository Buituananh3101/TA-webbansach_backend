package com.example.web_ban_sach.dao;

import com.example.web_ban_sach.entity.Sach;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.RequestParam;

@RepositoryRestResource(path="sach")
public interface SachRepository extends JpaRepository<Sach, Integer> {

    // ===== Các query cũ (tìm kiếm không lọc da_xoa) =====
    Page<Sach> findByTenSachContaining(
            @RequestParam("tenSach")  String tenSach,
            Pageable pageable);

    Page<Sach> findByDanhSachTheLoai_MaTheLoai(
            @RequestParam("maTheLoai") int maTheLoai,
            Pageable pageable);

    Page<Sach> findByTenSachContainingAndDanhSachTheLoai_MaTheLoai(
            @RequestParam("tenSach")  String tenSach,
            @RequestParam("maTheLoai") int maTheLoai,
            Pageable pageable);

    // ===== 123XoaTamThoi - Lọc theo da_xoa =====

    // Sách chưa bị xóa tạm thời (da_xoa = false hoặc null) — dùng cho user bình thường
    Page<Sach> findByDaXoaFalseOrDaXoaIsNull(Pageable pageable);

    // Sách đã bị xóa tạm thời (da_xoa = true) — dùng cho admin xem "thùng rác"
    Page<Sach> findByDaXoaTrue(Pageable pageable);

    // Tìm theo tên, chỉ sách chưa bị xóa
    Page<Sach> findByTenSachContainingAndDaXoaFalseOrTenSachContainingAndDaXoaIsNull(
            @RequestParam("tenSach") String tenSach1,
            @RequestParam("tenSach") String tenSach2,
            Pageable pageable);

    // Tìm theo tên trong thùng rác
    Page<Sach> findByTenSachContainingAndDaXoaTrue(
            @RequestParam("tenSach") String tenSach,
            Pageable pageable);

    // Tìm theo thể loại, chỉ sách chưa bị xóa
    Page<Sach> findByDanhSachTheLoai_MaTheLoaiAndDaXoaFalseOrDanhSachTheLoai_MaTheLoaiAndDaXoaIsNull(
            @RequestParam("maTheLoai") int maTheLoai1,
            @RequestParam("maTheLoai") int maTheLoai2,
            Pageable pageable);

    // Tìm theo tên + thể loại, chỉ sách chưa bị xóa
    Page<Sach> findByTenSachContainingAndDanhSachTheLoai_MaTheLoaiAndDaXoaFalse(
            @RequestParam("tenSach")  String tenSach,
            @RequestParam("maTheLoai") int maTheLoai,
            Pageable pageable);
    // ===== 123XoaTamThoi =====
}

