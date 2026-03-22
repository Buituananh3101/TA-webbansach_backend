package com.example.web_ban_sach.dao;

import com.example.web_ban_sach.entity.NguoiDung;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path="nguoi-dung")
public interface NguoiDungRepository extends JpaRepository<NguoiDung, Integer> {

    // user ko trùng
    boolean existsByTenDangNhap(String tenDangNhap);
    boolean existsByEmail(String email);

}
