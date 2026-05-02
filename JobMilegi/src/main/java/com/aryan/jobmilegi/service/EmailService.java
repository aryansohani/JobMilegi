package com.aryan.jobmilegi.service;

public interface EmailService {
    void sendEmail(String to, String subject, String text);
}