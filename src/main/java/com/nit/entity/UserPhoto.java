package com.nit.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="IMAGE")
@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class UserPhoto {
	
	@Id
	@SequenceGenerator(name="img1",initialValue = 10,allocationSize = 1)
	@GeneratedValue(generator = "img1",strategy = GenerationType.SEQUENCE)
	private Integer id;
	
	@NonNull
	@Column (name="filename")
	private String filename;
	@NonNull
	@Column(name="filetype")
	private String filetype;
	@NonNull
	@Lob
	@Column(name="fileData",columnDefinition = "LONGBLOB")
	private byte[] data;
	@NonNull
	@Column(name="creationtime")
	@CreationTimestamp
	private LocalDateTime creationtime;
	@NonNull
	@Column(name="updationtime")
	@UpdateTimestamp
	private LocalDateTime updationtime;
	
}
