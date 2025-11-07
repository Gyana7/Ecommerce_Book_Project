package com.nit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@Table(name="Book_Register")
@NoArgsConstructor
@RequiredArgsConstructor
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long bookid;
	@NonNull
	@Column(name="bookName")
	private String bookName;
	@NonNull
	@Column(name="author")
	private String author;
	@NonNull
	@Column(name="title")
	private String title;
	@NonNull
	@Column(name="price")
	private double price;
	
}
