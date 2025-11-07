package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nit.entity.AddToCartEntity;
import com.nit.entity.Book;
import com.nit.entity.Customer;
@Repository
public interface ICartToartRepo extends JpaRepository<AddToCartEntity, Integer> {
	
	public AddToCartEntity findByCustomerAndBook(Customer Customer , Book book);

}
