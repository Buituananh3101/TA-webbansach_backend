package com.example.web_ban_sach.servive;

import org.springframework.mail.SimpleMailMessage;

public interface EmailService {
    public void sendMessage(String from, String to, String subject, String text);
}
