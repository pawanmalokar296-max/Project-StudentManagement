package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.EmailOTP;
import com.example.demo.Repository.EmailRepository;

@Service
public class EmailService {
    
	@Autowired
	private JavaMailSender mailSender;

	@Autowired
	private EmailRepository emailRepository;

	// Generate and send OTP
	public void generateOtp(String email) {
		String otp = String.valueOf(new Random().nextInt(900000) + 100000); // 6-digit

		// save OTP with expiry (10 mins)
		EmailOTP otpEntity = emailRepository.findByEmail(email).orElse(new EmailOTP());
		otpEntity.setEmail(email);
		otpEntity.setOtp(otp);
		otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(10));
		emailRepository.save(otpEntity);

		// send email
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(email);
		message.setSubject("Your OTP Code");
		message.setText("Your OTP is: " + otp + "\n\nThis OTP will expire in 10 minutes.");
		mailSender.send(message);
	}

	// Verify OTP
	public boolean verifyOtp(String email, String enteredOtp) {
		Optional<EmailOTP> otpEntityOpt = emailRepository.findByEmail(email);

		if (otpEntityOpt.isPresent()) {
			EmailOTP otpEntity = otpEntityOpt.get();
			if (otpEntity.getOtp().equals(enteredOtp) && otpEntity.getExpiryTime().isAfter(LocalDateTime.now())) {
				return true; // ✅ valid OTP
			}
		}
		return false; // ❌ invalid or expired
	}
}
