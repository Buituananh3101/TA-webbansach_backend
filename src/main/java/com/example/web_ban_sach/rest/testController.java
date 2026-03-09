package com.example.web_ban_sach.rest;

import com.example.web_ban_sach.dao.ChiTietDonHangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class testController {
    private ChiTietDonHangRepository repository;

    @Autowired
    public testController(ChiTietDonHangRepository repository) {
        this.repository = repository;
    }

    @Autowired
    @GetMapping("/")
    public void test(){
        repository.findById(1L);
    }
}
