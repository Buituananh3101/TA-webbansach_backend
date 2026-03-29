package com.example.web_ban_sach.servive;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMailMessage;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    private JavaMailSender emailSender;

    @Autowired
    public EmailServiceImpl(JavaMailSender emailSender){
        this.emailSender = emailSender;
    }

    @Override
    public void sendMessage(String from, String to, String subject, String text) {
        // MimeMailMessage mimeMailMessage = new MimeMailMessage(); // Gửi có đính kèm ảnh hoặc j đó
        SimpleMailMessage message = new SimpleMailMessage(); // Nội dung thông thường
        message.setFrom(from);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        // message.setReplyTo(); Người dùng gửi phản hồi về 1 email khác

        emailSender.send(message);

    }
}
