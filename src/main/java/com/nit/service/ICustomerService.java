package com.nit.service;

import java.util.List;
import java.util.Optional;

import com.nit.entity.Customer;

public interface ICustomerService {

	 public Customer registerCustomer(Customer customer);

	 public Customer updateCustomer(Customer customer);

	 public List<Customer> getAllcustomer();

	 public Customer getCustomerById(Integer id);
	

}
