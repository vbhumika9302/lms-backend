package com.lms.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtpEmail(String email, String otp) {
        
        // 👇 ADD THIS LINE HERE (FIRST LINE INSIDE METHOD)
        System.out.println("MailSender: " + mailSender);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("LMS OTP Verification");
        message.setText("Your OTP is: " + otp);

        mailSender.send(message);

        System.out.println("Email sent to " + email);
    }
}