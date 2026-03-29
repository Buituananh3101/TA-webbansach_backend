package com.example.web_ban_sach.controller;

import com.example.web_ban_sach.dao.NguoiDungRepository;
import com.example.web_ban_sach.entity.NguoiDung;
import com.example.web_ban_sach.security.JwtResponse;
import com.example.web_ban_sach.security.LoginRequest;
import com.example.web_ban_sach.servive.JwtService;
import com.example.web_ban_sach.servive.TaiKhoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000/")// Cho phép 1 server được gọi trực tiếp  vào post
@RequestMapping("/tai-khoan")
public class TaiKhoanController {

    @Autowired
    private TaiKhoanService taiKhoanService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JwtService jwtService;


    @PostMapping("/dang-ky")
    public ResponseEntity<?> dangKyNguoiDung(@Validated @RequestBody NguoiDung nguoiDung){
        ResponseEntity<?> response = taiKhoanService.dangKyNguoiDung(nguoiDung);
        return response;
    }


    @GetMapping("/kich-hoat")
    public ResponseEntity<?> kichHoatTaiKhoan(@RequestParam String email, @RequestParam String maKichHoat){
        ResponseEntity<?> response = taiKhoanService.kichHoatTaiKhoan(email,maKichHoat);
        return response;
    }

    @PostMapping("dang-nhap")
    public ResponseEntity<?> dangNhap(@RequestBody LoginRequest  loginRequest){
        // Xác thực bằng tên dăng nhập và mật khâur
        try {
           Authentication authentication = authenticationManager.authenticate(
                   new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
                   );
           if(authentication.isAuthenticated()){
               final String jwt = jwtService.generateToken(loginRequest.getUsername());
               return  ResponseEntity.ok(new JwtResponse(jwt));
           }
        }catch (AuthenticationException e){
            return  ResponseEntity.badRequest().body("Tên đăng nhập hoặc mật khẩu sai");
        }
        return ResponseEntity.badRequest().body("Xác thực không thành công");
    }
}
