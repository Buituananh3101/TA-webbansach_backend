package com.example.web_ban_sach.controller;

import com.example.web_ban_sach.dao.NguoiDungRepository;
import com.example.web_ban_sach.entity.NguoiDung;
import com.example.web_ban_sach.servive.TaiKhoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tai-khoan")
public class TaiKhoanController {

    @Autowired
    private TaiKhoanService taiKhoanService;

    @CrossOrigin(origins = "http://localhost:3000/") // Cho phép 1 server được gọi trực tiếp  vào post
    @PostMapping("/dang-ky")
    public ResponseEntity<?> dangKyNguoiDung(@Validated @RequestBody NguoiDung nguoiDung){
        ResponseEntity<?> response = taiKhoanService.dangKyNguoiDung(nguoiDung);
        return response;
    }

    @CrossOrigin(origins = "http://localhost:3000/") // Cho phép 1 server được gọi trực tiếp  vào post
    @GetMapping("/kich-hoat")
    public ResponseEntity<?> kichHoatTaiKhoan(@RequestParam String email, @RequestParam String maKichHoat){
        ResponseEntity<?> response = taiKhoanService.kichHoatTaiKhoan(email,maKichHoat);
        return response;
    }
}
