package com.nit.serviceimpl;

import java.io.IOException;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nit.entity.UserPhoto;
import com.nit.repository.IFilesuploadRepo;
import com.nit.service.IFilesUploadService;
@Service
public class UploadFilesServiceImpl implements IFilesUploadService {
	
	@Autowired
	private IFilesuploadRepo filesrepo;

	@Override
	public UserPhoto insertFile(MultipartFile file) throws IOException {
		
		UserPhoto files= new UserPhoto();
		files.setFilename(file.getOriginalFilename());
		files.setFiletype(file.getContentType());
		files.setData(file.getBytes());
		files.setCreationtime(LocalDateTime.now());
		
		UserPhoto save = filesrepo.save(files);
		
		//return "inserted sucessfully"+ file.getOriginalFilename() ;
		return save;
		
		
	}

	
	
	

}
