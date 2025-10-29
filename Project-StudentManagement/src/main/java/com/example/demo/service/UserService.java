package com.example.demo.service;


import com.example.demo.DTO.ProfileDTO;
import com.example.demo.DTO.SignUp;
import com.example.demo.Entity.LoginUser;

public interface UserService {
	
	public void saveUser(SignUp signUp);
	public LoginUser saveUpdateProfile(String userName, ProfileDTO profileDTO);	
	public void deleteUser(String userName);
	public LoginUser getUserByuserName(String userName);


}
