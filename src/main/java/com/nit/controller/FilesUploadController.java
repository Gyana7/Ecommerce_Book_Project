package com.nit.controller;



import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.nit.dto.FilesDto;
import com.nit.entity.UserPhoto;
import com.nit.model.ResponseMessage;
import com.nit.service.IFilesUploadService;
import com.nit.utility.Constant;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;


@RestController
@RequestMapping
@Tag(name = "UserFileUploadsController",description = "upload , update and delete")

public class FilesUploadController {
	
	@Autowired
	private IFilesUploadService fileservice;
	//@SuppressWarnings("unused")
	
	
	@PostMapping(value="/uplodfiles",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	@Operation(summary = "upload Files", description = "upload files")
	@ApiResponses({
	    @ApiResponse(responseCode = "200", description = "files upload sucesss"),
	    @ApiResponse(responseCode = "400", description = "files are not supported"),
	    @ApiResponse(responseCode = "500", description = "Internal server error"),
	})
	public ResponseEntity<?> uploadFile(@RequestPart() MultipartFile file){
		try {
			if(file==null || file.isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "Files should not be empty"));
			}
			UserPhoto insertFile = fileservice.insertFile(file);
			
			FilesDto filedto= new FilesDto();
			filedto.setFiletype(insertFile.getFiletype());
			filedto.setCreationtime(insertFile.getCreationtime());
			filedto.setFilename(insertFile.getFilename());
			
			if(insertFile!=null) {
		
			return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constant.Success, "files upload sucessfully",filedto));	
			}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "File upload failed"));
			}
		}catch(Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constant.Failed, "Files are not supported"));
		}
		
		
		
	}
	@PostMapping(value="/uploadMultiplefiles",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	@Operation(summary = "upload multiple Files", description = "upload multiples files")
	@ApiResponses({
	    @ApiResponse(responseCode = "200", description = "files upload sucesss"),
	    @ApiResponse(responseCode = "400", description = "files are not supported"),
	    @ApiResponse(responseCode = "500", description = "Internal server error"),
	})
	public ResponseEntity<List<Object>>uploadMultipleFiles(@RequestPart MultipartFile[] files){
//		List<Object> list= Arrays.stream(files)
//			.map(s->{
//			try {
//				//this.uploadFile(s);
//				return uploadFile(s); 
//				
//			}catch(Exception e) {
//			return "file failed to upload "+ e.getLocalizedMessage();
//				
//			}
//		}).collect(Collectors.toList());
//		return ResponseEntity.ok(list);
		
		List<Object> list= new ArrayList<>();
		
		// loop over each upload files
		for(MultipartFile file:files) {
			try {
			Object uploadresult=uploadFile(file);
			list.add(uploadresult);
			}catch(Exception e) {
				e.getLocalizedMessage();
			}
		}
		return ResponseEntity.ok(list);
		
	}
}
