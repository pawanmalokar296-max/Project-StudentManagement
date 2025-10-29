package com.example.demo.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.EmailOTP;
@Service
public interface EmailRepository extends JpaRepository<EmailOTP, Long> {

	    Optional<EmailOTP> findByEmail(String email);
	    
}
	
