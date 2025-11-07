package com.nit.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.nit.dto.LoginDto;
import com.nit.dto.UserDto;
import com.nit.dto.UserRegisterDto;
import com.nit.entity.UserRegister;

public interface IuserService {
	
	public UserRegister InsertUser(UserRegisterDto userdto);
	public UserDto getUser(Integer id);
	public UserRegister checkUser(LoginDto userlogindto);
	public UserRegister uploadMultiuser(UserRegisterDto userdto, MultipartFile[] files);
	public List<UserRegister> getAlluser();

}
