package com.nit.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FilesDto {

	private String filename;
	private String filetype;
	private LocalDateTime creationtime;

}
