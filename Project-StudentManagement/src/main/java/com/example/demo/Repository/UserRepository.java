package com.example.demo.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.LoginUser;

@Service
@Repository
public interface UserRepository extends JpaRepository<LoginUser, Integer>{

	public boolean existsByEmail(String email);
	public boolean existsByMobileNumber(String mobileNumber);
	Optional<LoginUser> findByUserName(String username);
}
