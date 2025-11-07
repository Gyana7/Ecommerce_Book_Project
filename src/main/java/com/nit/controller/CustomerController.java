package com.nit.controller;

import java.net.HttpURLConnection;
import java.util.List;
import java.util.NoSuchElementException;

import org.apache.commons.logging.LogFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nit.entity.Customer;

import com.nit.model.ResponseMessage;
import com.nit.service.ICustomerService;

import com.nit.utility.Constant;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
public class CustomerController {
	@Autowired
	private ICustomerService service;
	
	
	private static final Logger logger= LoggerFactory.getLogger(CustomerController.class);

	@PostMapping("/addcustomer")
	@Operation(summary = "Post Customer", description = "create new Customer")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "Customer created successfully"),
			@ApiResponse(responseCode = "400", description = "Badrequest"),
			@ApiResponse(responseCode = "500", description = "Internal server Error"),

	})
	public ResponseEntity<ResponseMessage> RegisterCustomer(@RequestBody Customer customer) {
		logger.info(" Customer Registration controller layer calling or started");
		try {
			
			if (customer.getName() == null || customer.getName().isEmpty() || customer.getAdress() == null
					|| customer.getAdress().isEmpty()) {
				
				logger.debug("recived Customer data:{}",customer);
				logger.warn("missing name and adress registration request");
				logger.error("Customer Registration name or Adress missing: Bad reg data");
				
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
						HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "name or adress can not be empty"));
			}
			Customer register = service.registerCustomer(customer);
			if (register != null) {
				 logger.info("Customer registration successful for ID: {}", register.getCid());  
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constant.Success,
						"Customer register Sucessfully", register));
			} else {
				 logger.warn("Customer registration returned null from service layer");
				 logger.info("Registration controller layer calling completed");  
                 logger.warn("User Registration service return null : registration failed"); 
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
						HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "Customer register failed", register));
			}

		} catch (Exception e) {
			logger.error("New Customer Registation process failed in Bookstore-DB . Exception:" +e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(
					HttpURLConnection.HTTP_INTERNAL_ERROR, Constant.Failed, "Internal server error"));

		}

	}
	@PutMapping("/updateCustomer")
	
	@Operation(summary = "update Customer", description = "Update  Exisiting Customer")
	@ApiResponses({@ApiResponse(responseCode = "201", description = "Customer updated successfully"),
		@ApiResponse(responseCode = "400", description = "Badrequest"),
		@ApiResponse(responseCode = "500", description = "Internal server Error"),

})
	public ResponseEntity<ResponseMessage> updateCustomer( @RequestBody Customer customer) {
		logger.info("Update controller layer calling or started");
		try {
			
			if (customer.getName() == null || customer.getName().isEmpty() || customer.getAdress() == null
					|| customer.getAdress().isEmpty()) {
				logger.debug("recived Customer data:{}",customer);
				logger.warn("missing name and adress updation request");
				logger.error("Customer updatation name or Adress missing: Bad update data");
				
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
						HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "name or adress can not be empty"));
			}
			
			if(customer.getCid()==null) {
				logger.warn("missing id updation request");
				logger.error("Customer updation id missind : Bad update data");
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
						HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "Customer id is required for Update"));
			}else {
				
			Customer updateCustomer = service.updateCustomer(customer);
			logger.info("Customer update successful for ID: {}", updateCustomer.getCid()); 
			logger.info("updation controller layer calling completed");  
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constant.Success,
					"Customer updated Sucessfully", updateCustomer));
			}
					
			
	}catch(NoSuchElementException e) {
		logger.error("Existing Customer Updation process failed in Bookstore-DB . Exception:" ,e.getMessage());

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseMessage(HttpURLConnection.HTTP_NOT_FOUND,
				 Constant.Failed,"Customer not found with ID: " + customer.getCid()));
	}
		
	catch(Exception e) {
		logger.error("Existing Customer Updation process failed in Bookstore-DB . Exception:" ,e.getMessage());

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(
				HttpURLConnection.HTTP_INTERNAL_ERROR, Constant.Failed, "Internal server error"));

		}
	}
	
	
	// Get the Customer
	@GetMapping("/getallcustomer")	
	@Operation(summary = "GetAll Customer", description = "GetAll Customer")
	public ResponseEntity<ResponseMessage> getAllCustomer(){
		logger.info("GetAllCustomer layer is Calling strated");
		try {
		List<Customer> Allcustomer=service.getAllcustomer();
		if(Allcustomer.isEmpty()||Allcustomer.size()==0) {
			logger.debug("getting Customer data: {}",Allcustomer);
		
			logger.error("All Customer fetching failed");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseMessage(HttpURLConnection.HTTP_NOT_FOUND,Constant.Failed,"No customer is available"));
		}else {
			 logger.info("Fetched {} customers successfully", Allcustomer.size());
	            logger.info("GetAllCustomer controller layer completed");
			return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constant.Success,"List of Customer is Avialble with count =: " +Allcustomer.size(),Allcustomer));
		}
		}catch(Exception e) {
			logger.error(" Customer Getting process failed in Bookstore-DB . Exception:" ,e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR,Constant.Failure,"Internal server Error"));
 
		}
	}
	
	// Get Single Customer Based on Id
	@GetMapping("/getcustomer/{id}")
	
	@Operation(summary ="Get Customer", description = "Get customer Based on id")
	@ApiResponses({@ApiResponse(responseCode = "200", description = "Customer found sucessfully"),
		@ApiResponse(responseCode = "400", description = "Badrequest"),
		@ApiResponse(responseCode = "500", description = "Internal server Error"),

})
	public ResponseEntity<ResponseMessage> getCustomer(@PathVariable Integer id){
		logger.info("getCustomer layer calling or started");
		if(id==null) {
			logger.warn("id is missing for get User  ");
			logger.debug("getting Customer data: {}",id);
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "id should not be empty"));
		}
		Customer customerById = service.getCustomerById(id);
		if(customerById!=null) {
			 logger.info("Fetched {} customers successfully", customerById);
	            logger.info("GetCustomer controller layer completed");
			return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constant.Success,"customer are avilable in ", customerById));

		}
		return null;
	}

}// close the class
