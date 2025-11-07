package com.nit.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "CART")
@Data
@RequiredArgsConstructor
@AllArgsConstructor
@NoArgsConstructor
public class AddToCartEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@NonNull
	private Integer quantity;
	@NonNull
	private double totalprice;
	@NonNull
	@ManyToOne
	@JoinColumn(name = "cust_id", updatable = false)
	private Customer customer;
	

	@ManyToOne
	@JoinColumn(name = "book_id", updatable = false)
	@NonNull
	private Book book;

	@CreationTimestamp
	private LocalDateTime createtime;
	
	
	public AddToCartEntity( Integer quantity,  Customer customer, Book book) {

		this.quantity = quantity;
		this.customer = customer;
		this.book = book;
	}

}
