package com.nit.serviceimpl;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nit.dto.LoginDto;
import com.nit.dto.UserDto;
import com.nit.dto.UserRegisterDto;
import com.nit.entity.UserPhoto;
import com.nit.entity.UserRegister;
import com.nit.mongoEntity.UserRegistermongo;
import com.nit.repository.IFilesuploadRepo;
import com.nit.repository.IUserRepository;
import com.nit.repositorymongo.IUserMongoRepo;
import com.nit.service.IuserService;

@Service
public class UserRegisterServiceImpl implements IuserService {
	@Autowired
	private IUserRepository repository;
	
	@Autowired
	private IFilesuploadRepo filesrepo;
	@Autowired
	private IUserMongoRepo mangorepo;

	@Override
	public UserRegister InsertUser(UserRegisterDto userdto) {
		UserRegister register= new UserRegister();
		UserRegistermongo mangouser = new UserRegistermongo();
		try {
			
			register.setFirstname(userdto.getFirstname());
			register.setLastname(userdto.getLastname());
			register.setEmail(userdto.getEmail());
			String encoded= Base64.getEncoder().encodeToString(userdto.getPassword().getBytes(StandardCharsets.UTF_8));
			register.setPassword(encoded);
			register.setMobileno(userdto.getMobileno());
			
			register = repository.save(register);
			
			
			mangouser.setFirstname(userdto.getFirstname());
			mangouser.setLastname(userdto.getLastname());
			mangouser.setEmail(userdto.getEmail());
			String encoded1= Base64.getEncoder().encodeToString(userdto.getPassword().getBytes(StandardCharsets.UTF_8));
			mangouser.setPassword(encoded1);
			mangouser.setMobileno(userdto.getMobileno());
			mangorepo.save(mangouser);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return register;
	}

	@Override
	public UserDto getUser(Integer id) {
		UserRegister user = repository.findById(id).orElseThrow(()-> new RuntimeException("user not found"));
		return new UserDto(user.getFirstname(),user.getLastname());
	}

	@Override
	public UserRegister checkUser(LoginDto userlogindto) {
		UserRegister user = repository.findByemail(userlogindto.getEmail()).
				orElse(null);
		
		if(user == null) {
			return null;
		}

		// convert encripted password to string
		String oldpassword= new String(Base64.getDecoder().decode(user.getPassword()));
		// compare new password to database encripted password
		if(oldpassword.equals(userlogindto.getPassword())) {
			return user; // login sucess
		}else {
			return null; // invalid password
		}
		
		
	}

	@Override
	public UserRegister uploadMultiuser(UserRegisterDto userdto, MultipartFile[] files) {
		UserRegister user = new UserRegister();
		try {
			user.setEmail(userdto.getEmail());
			user.setFirstname(userdto.getFirstname());
			user.setLastname(userdto.getLastname());
			user.setMobileno(userdto.getMobileno());
			user.setPassword(
					Base64.getEncoder().encodeToString(userdto.getPassword().getBytes(StandardCharsets.UTF_8)));
			user = repository.save(user);

			if (files != null && files.length > 0) {

				for (MultipartFile file : files) {
					UserPhoto photo = new UserPhoto();
					photo.setFilename(file.getOriginalFilename());
					photo.setFiletype(file.getContentType());
					photo.setData(file.getBytes());
					photo.setCreationtime(LocalDateTime.now());
					UserPhoto save = filesrepo.save(photo);

				}

			}

		} catch (Exception e) {

		}
		return user;
	}

	@Override
	@Cacheable("getusers")
	public List<UserRegister> getAlluser() {
		List<UserRegister> list = repository.findAll();
		System.err.println("get all user from the table.....");
		return list;
	}

	

}
