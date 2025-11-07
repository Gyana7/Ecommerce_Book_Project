package com.nit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookDto {
	@NotBlank(message ="Name cannot blank")
	@Schema(description ="Book name",example = "Enter Book name")
	private String bookName;
	@NotBlank(message ="Title cannot blank")
	@Schema(description ="Book Title",example = "Enter  Book Title ")
	private String titile;
	
	private String author;
	private double price;
}
