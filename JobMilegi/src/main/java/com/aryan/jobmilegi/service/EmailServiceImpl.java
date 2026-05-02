package com.aryan.jobmilegi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void sendEmail(String to, String subject, String text) {

        System.out.println("EMAIL SENDING...");

        try {
            SimpleMailMessage message = new SimpleMailMessage();

            // 🔥 IMPORTANT (fix Gmail issue)
            message.setFrom("aryan.112123@gmail.com");

            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);

            mailSender.send(message);

            System.out.println("EMAIL SENT SUCCESSFULLY");

        } catch (Exception e) {
            System.out.println("❌ MAIL FAILED INSIDE SERVICE: " + e.getMessage());
            throw e; // propagate to service layer
        }
    }
}