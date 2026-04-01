package com.example.web_ban_sach.servive;

import com.example.web_ban_sach.dao.NguoiDungRepository;
import com.example.web_ban_sach.entity.NguoiDung;
import com.example.web_ban_sach.entity.ThongBao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TaiKhoanService {

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    private NguoiDungRepository nguoiDungRepository;
    @Autowired
    private EmailService emailService;

    public ResponseEntity<?> dangKyNguoiDung(NguoiDung nguoiDung) {

        // Kiểm tra tên dăng nhập tồn tại chưa
        if (nguoiDungRepository.existsByTenDangNhap(nguoiDung.getTenDangNhap())) {
            return ResponseEntity.badRequest().body(new ThongBao("Tên đăng nhập đã tồn tại"));
        }
        // Kiểm tra email tồn tại chưa
        if (nguoiDungRepository.existsByEmail(nguoiDung.getEmail())) {
            return ResponseEntity.badRequest().body(new ThongBao("Email đã tồn tại"));
        }

        // Mã hóa mật khẩu
        String encryptPassword = passwordEncoder.encode(nguoiDung.getMatKhau());
        nguoiDung.setMatKhau(encryptPassword);

        // Gán và mở thông tin kích hoạt
        nguoiDung.setMakichHoat(taoMaKichHoat());
        nguoiDung.setDaKichHoat(false);

        // Lưu người dùng vào CSDL
        NguoiDung nguoiDung_daDangKy = nguoiDungRepository.save(nguoiDung);

        // Gửi email (Sau khi lưu được thì mới gửi)
        guiEmailKichHoat(nguoiDung.getEmail(), nguoiDung.getMakichHoat());

        return ResponseEntity.ok("Đăng ký thành công");

    }

    // Functions gửi email
    private String taoMaKichHoat() {
        return UUID.randomUUID().toString(); // Tạo text ngẫu nhiên
    }

    private void guiEmailKichHoat(String email, String maKichHoat) {
        String subject = "Kích hoạt tài khoản của bạn tại WebBanSach";
        String text = "Dùng mã sau để kích hoạt tài khoản < " + email + " >: " + maKichHoat;
        text += "Click vào link để kích hoạt tài khoản: ";
        String url = "http://localhost:3000/kich-hoat/" + email + "/" + maKichHoat;
        text += url;
        emailService.sendMessage("31012006luuvideo1@gmail.com", email, subject, text);
    }

    public ResponseEntity<?> kichHoatTaiKhoan(String email, String maKichHoat) {
        NguoiDung nguoiDung = nguoiDungRepository.findByEmail(email);
        if (nguoiDung == null) {
            return ResponseEntity.badRequest().body(new ThongBao("Người dùng không tồn tại"));
        }
        if (nguoiDung.isDaKichHoat()) {
            return ResponseEntity.badRequest().body(new ThongBao("Tài khoản đẫ được kích hoạt"));
        }

        if (maKichHoat.equals((nguoiDung.getMakichHoat()))) {
            nguoiDung.setDaKichHoat(true);
            nguoiDungRepository.save(nguoiDung);
            return ResponseEntity.ok("Kích hoạt tài khoản thành công");
        } else {
            return ResponseEntity.badRequest().body(new ThongBao("Mã kích hoạt sai -_-!"));
        }
    }

    // Tự xóa mỗi 1 phút
    @Scheduled(fixedDelay = 1 * 60 * 1000)
    public void xoaTaiKhoanChuaKichHoat() {
        List<NguoiDung> danhSach = nguoiDungRepository.findAll();
        int demDaXoa = 0;
        for (NguoiDung nd : danhSach) {
            if (!nd.isDaKichHoat()) {
                nguoiDungRepository.delete(nd);
                demDaXoa++;
            }
        }
        if (demDaXoa > 0) {
            System.out.println("[Cleanup] Đã xóa " + demDaXoa + " tài khoản chưa kích hoạt.");
        }
    }
}
