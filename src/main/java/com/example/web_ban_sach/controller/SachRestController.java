package com.example.web_ban_sach.controller;

import com.example.web_ban_sach.dao.SachRepository;
import com.example.web_ban_sach.entity.Sach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

// 123XoaTamThoi - Controller tùy chỉnh xử lý xóa tạm thời và khôi phục sách
@RestController
@RequestMapping("/sach")
@CrossOrigin(origins = "http://localhost:3000")
public class SachRestController {

    @Autowired
    private SachRepository sachRepository;

    // 123XoaTamThoi - PATCH: Xóa tạm thời sách (đặt da_xoa = true)
    @PatchMapping("/{id}/xoa-tam-thoi")
    public ResponseEntity<?> xoaTamThoi(@PathVariable int id) {
        Optional<Sach> optional = sachRepository.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Sach sach = optional.get();
        // 123XoaTamThoi - đặt da_xoa = true thay vì xóa hẳn
        sach.setDaXoa(true);
        sachRepository.save(sach);
        Map<String, Object> result = new HashMap<>();
        result.put("message", "Đã xóa tạm thời sách: " + sach.getTenSach());
        result.put("maSach", sach.getMaSach());
        result.put("tenSach", sach.getTenSach());
        result.put("daXoa", sach.getDaXoa());
        return ResponseEntity.ok(result);
    }

    // 123XoaTamThoi - PATCH: Khôi phục sách (đặt da_xoa = false)
    @PatchMapping("/{id}/khoi-phuc")
    public ResponseEntity<?> khoiPhuc(@PathVariable int id) {
        Optional<Sach> optional = sachRepository.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Sach sach = optional.get();
        // 123XoaTamThoi - đặt lại da_xoa = false để khôi phục
        sach.setDaXoa(false);
        sachRepository.save(sach);
        Map<String, Object> result = new HashMap<>();
        result.put("message", "Đã khôi phục sách: " + sach.getTenSach());
        result.put("maSach", sach.getMaSach());
        result.put("tenSach", sach.getTenSach());
        result.put("daXoa", sach.getDaXoa());
        return ResponseEntity.ok(result);
    }

    // 123XoaTamThoi - GET: Danh sách sách đã bị xóa tạm thời (thùng rác) cho admin
    @GetMapping("/da-xoa")
    public ResponseEntity<?> danhSachDaXoa(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String tenSach
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("maSach").descending());
        Page<Sach> result;

        if (tenSach != null && !tenSach.isBlank()) {
            // 123XoaTamThoi - tìm theo tên trong thùng rác
            result = sachRepository.findByTenSachContainingAndDaXoaTrue(tenSach, pageable);
        } else {
            // 123XoaTamThoi - lấy tất cả sách đã bị xóa tạm thời
            result = sachRepository.findByDaXoaTrue(pageable);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("content", result.getContent());
        response.put("totalElements", result.getTotalElements());
        response.put("totalPages", result.getTotalPages());
        response.put("currentPage", result.getNumber());
        return ResponseEntity.ok(response);
    }
}
// 123XoaTamThoi
