package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.ProfileDTO;
import com.example.demo.DTO.SignUp;
import com.example.demo.Entity.LoginUser;
import com.example.demo.Repository.UserRepository;
import com.example.demo.UserServiceException.UserServiceException;

@Service
public class UserServiceIMPL implements UserService {
      
	@Autowired
	 UserRepository repository;
	
	public void saveUser(SignUp signUp) {
		// TODO Auto-generated method stub

		LoginUser user = new LoginUser();
		user.setUserName(signUp.getUserName());
		user.setFirstName(signUp.getFirstName());
		user.setLastName(signUp.getLastName());
		user.setEmail(signUp.getEmail());
		user.setPassword(signUp.getPassword());
		user.setMobileNumber(signUp.getMobileNumber());

		boolean exist1 = repository.existsByEmail(signUp.getEmail());

		if (exist1 == true) {

			throw new UserServiceException("already exist", HttpStatus.CONFLICT);
		}

		repository.save(user);
		
		boolean exist2 = repository.existsByMobileNumber(signUp.getMobileNumber());

		if (exist2 == true) {

			throw new UserServiceException(" Mobile Number already exist", HttpStatus.CONFLICT);
		}

		repository.save(user);
		
	}

	@Override
	public LoginUser saveUpdateProfile(String userName, ProfileDTO profileDTO) {
		// Find the existing user by username
		LoginUser existingUser = repository.findByUserName(userName)
				.orElseThrow(() -> new UserServiceException("User not found", HttpStatus.NOT_FOUND));

		// Update only if the new value is not null
		if (profileDTO.getFirstName() != null) {
			existingUser.setFirstName(profileDTO.getFirstName());
		}
		if (profileDTO.getLastName() != null) {
			existingUser.setLastName(profileDTO.getLastName());
		}
		if (profileDTO.getEmail() != null) {
			existingUser.setEmail(profileDTO.getEmail());
		}

		if (profileDTO.getAddress() != null) {
			existingUser.setAddress(profileDTO.getAddress());
		}

		if (profileDTO.getEducation() != null) {
			existingUser.setEducation(profileDTO.getEducation());
		}

		if (profileDTO.getGender() != null) {
			existingUser.setGender(profileDTO.getGender());
		}

		if (profileDTO.getDob() != null) {
			existingUser.setDob(profileDTO.getDob());
		}

		if (profileDTO.getStatus() != null) {
			existingUser.setStatus(profileDTO.getStatus());
		}

		if (profileDTO.getParentsContact() != null) {
			existingUser.setParentsContact(profileDTO.getParentsContact());
		}

		if (profileDTO.getCreatedDate() != null) {
			existingUser.setCreatedDate(profileDTO.getCreatedDate());
		}

		if (profileDTO.getMobileNumber() != null) {
			existingUser.setMobileNumber(profileDTO.getMobileNumber());
		}

		if (profileDTO.getAdharCard() != null) {
			existingUser.setAdharCard(profileDTO.getAdharCard());
		}

		if (profileDTO.getAge() != null) {
			existingUser.setAge(profileDTO.getAge());
		}

		if (profileDTO.getPassoutYear() != null) {
			existingUser.setPassoutYear(profileDTO.getPassoutYear());
		}

		if (profileDTO.getUnaNumber() != null) {
			existingUser.setUnaNumber(profileDTO.getUnaNumber());
		}

		// Save updated user
		return repository.save(existingUser);
	}

	@Override
	public void deleteUser(String userName) {
		// TODO Auto-generated method stub

		LoginUser user = repository.findByUserName(userName)
				.orElseThrow(() -> new UserServiceException("User not found"));

		repository.delete(user);
	}

	@Override
	public LoginUser getUserByuserName(String userName) {
		// TODO Auto-generated method stub
		return repository.findByUserName(userName)
				.orElseThrow(() -> new UserServiceException("User not found"));
	}

}


