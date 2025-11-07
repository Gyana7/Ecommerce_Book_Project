package com.nit.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.nit.entity.UserPhoto;

public interface IFilesUploadService {
	public UserPhoto insertFile(MultipartFile file) throws IOException;
	
	

}
