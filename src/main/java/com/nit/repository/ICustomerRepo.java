package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.Customer;

public interface ICustomerRepo extends JpaRepository<Customer, Integer> {

}
