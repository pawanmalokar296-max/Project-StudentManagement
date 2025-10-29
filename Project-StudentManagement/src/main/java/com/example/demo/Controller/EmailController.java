package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.EmailService;

@RestController
@RequestMapping("/otp")
public class EmailController {
          
	@Autowired
	EmailService emailService;

	// Send OTP
	@PostMapping("/send")
	public String sendOtp(@RequestParam String email) {
		emailService.generateOtp(email);
		return "✅ OTP sent to " + email;
	}

	// Verify OTP
	@PostMapping("/verify")
	public String verifyOtp(@RequestParam String email, @RequestParam String otp) {
		boolean isValid = emailService.verifyOtp(email, otp);
		return isValid ? "✅ OTP verified successfully!" : "❌ Invalid or expired OTP!";
	}

}
