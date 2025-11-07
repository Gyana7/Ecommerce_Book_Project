package com.nit.serviceimpl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.Exception.CustomerIdNotFoundException;
import com.nit.entity.Customer;
import com.nit.mongoEntity.Customermongo;
import com.nit.repository.ICustomerRepo;
import com.nit.repositorymongo.ICustomermongo;
import com.nit.service.ICustomerService;

@Service
public class RegisterCustomer implements ICustomerService {
	@Autowired
	private ICustomerRepo curepo;
	@Autowired
	private ICustomermongo cumongo;

	@Override
	public Customer registerCustomer(Customer customer) {
		boolean isNewCustomer=customer.getCid()==null;
		
		if(isNewCustomer) {
			// save the new Customer
			curepo.save(customer);
			
		}
			// update the Customer
			Customer registerCustomer = curepo.save(customer);
			
			
			Customermongo monocustomer= new Customermongo();
			if(isNewCustomer) {
				// save the new Customer
			
				monocustomer.setAdress(customer.getAdress());
				monocustomer.setMobile(78907900l);
				monocustomer.setName(customer.getName());
				
				cumongo.save(monocustomer);
				
				
			}
			
			
		
		return registerCustomer;
	}

	@Override
	public Customer updateCustomer(Customer customer) {
		Optional<Customer> checkcustomer = curepo.findById(customer.getCid());
		
		if(checkcustomer.isPresent()) {
			Customer existing = checkcustomer.get();
			
			if(customer.getName()!=null) {
				existing.setName(customer.getName());
			}
			
			if(customer.getAdress()!=null) {
				existing.setAdress(customer.getAdress());
			}
			Customer updatecustomer = curepo.save(existing);
			 return updatecustomer;
		}else {
			throw new CustomerIdNotFoundException("Customer not found with ID: " + customer.getCid());
		}
		 
		
		
	}

	@Override
	public List<Customer> getAllcustomer() {
		List<Customer> list= curepo.findAll();
		return list;
	}

	@Override
	public Customer getCustomerById(Integer id) {
		
		Optional<Customer> byId = curepo.findById(id);
		if(!byId.isPresent()) {
			throw new CustomerIdNotFoundException("customer id is not avilable");
		}
		
	
		Customer customer = byId.get();
		
		return customer;
	}
	

}
