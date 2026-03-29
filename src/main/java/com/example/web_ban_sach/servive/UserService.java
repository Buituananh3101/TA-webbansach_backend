package com.example.web_ban_sach.servive;

import com.example.web_ban_sach.entity.NguoiDung;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {

    public NguoiDung findByUsername(String tenDangNhap);
}
