package com.nit.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nit.dto.BookDto;
import com.nit.entity.Book;
import com.nit.entity.Customer;
import com.nit.model.ResponseMessage;
import com.nit.service.IBookService;
import com.nit.utility.Constant;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
public class BookRegisterController {
	@Autowired
	private IBookService bookservice;
	
	private static final Logger logger= LoggerFactory.getLogger(BookRegisterController.class);

	@PostMapping("/savebook")
	@Operation(summary = "Post BookRegister", description = "register new Book")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "Book register successfully"),
			@ApiResponse(responseCode = "400", description = "Badrequest"),
			@ApiResponse(responseCode = "500", description = "Internal server Error"),

	})
	public ResponseEntity<ResponseMessage> RegisterBook(@RequestBody BookDto book) {
		logger.info(" book Registration controller layer calling or started");
		try {
			
			if (book.getBookName() == null || book.getBookName().isEmpty() || book.getTitile() == null
					|| book.getTitile().isEmpty()) {
				
				logger.debug("recived book data:{}",book);
				logger.warn("missing bookname and bookTitle registration request");
				logger.error("book Registration bookname or bookTitle missing: Bad reg data");
				
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
						HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "bookname or bookTitle can not be empty"));
			}
			Book registerbook = bookservice.registerCustomerBook(book);
			if (registerbook != null) {
				 logger.info("CustomerBook registration successful for ID: {}", registerbook.getBookid());  
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constant.Success,
						"CustomerBook register Sucessfully", registerbook));
			} else {
				 logger.warn("CustomerBook registration returned null from service layer");
				 logger.info(" CustomerBook Registration controller layer calling completed");  
                 logger.warn("CustomerBook Registration service return null : registration failed"); 
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
						HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "CustomerBook register failed", registerbook));
			}

		} catch (Exception e) {
			logger.error("New CustomerBook Registation process failed in Bookstore-DB . Exception:" +e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(
					HttpURLConnection.HTTP_INTERNAL_ERROR, Constant.Failed, "Internal server error"));

		}

	}
	
	
	// Get the books
		@GetMapping("/getallbooks")	
		@Operation(summary = "GetAll Books", description = "GetAll Books")
		@ApiResponses({ @ApiResponse(responseCode = "200", description = "Book gets successfully"),
			@ApiResponse(responseCode = "400", description = "Badrequest"),
			@ApiResponse(responseCode = "500", description = "Internal server Error"),

	})
		public ResponseEntity<ResponseMessage> getAllCustomer(){
			logger.info("GetAllBooks layer is Calling strated");
			try {
			List<Book> Allbook=bookservice.getAllcustomerBooks();
			if(Allbook.isEmpty()||Allbook.size()==0) {
				logger.debug("getting Books data: {}",Allbook);
			
				logger.error("All books fetching failed");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseMessage(HttpURLConnection.HTTP_NOT_FOUND,Constant.Failed,"No books is available"));
			}else {
				 logger.info("Fetched {} books successfully", Allbook.size());
		            logger.info("GetAllookCustomer controller layer completed");
				return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constant.Success,"List of book is Avialble with count =: " +Allbook.size(),Allbook));
			}
			}catch(Exception e) {
				logger.error(" books Getting process failed in Bookstore-DB . Exception:" ,e);
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR,Constant.Failure,"Internal server Error"));
	 
			}
		}
		
		
		// Get Single Customer Based on Id
		@GetMapping("/getcustomerBook/{id}")
		
		@Operation(summary ="Get CustomerBook", description = "Get customerbook Based on id")
		@ApiResponses({@ApiResponse(responseCode = "200", description = "Customerbook found sucessfully"),
			@ApiResponse(responseCode = "400", description = "Badrequest"),
			@ApiResponse(responseCode = "500", description = "Internal server Error"),

	})
		public ResponseEntity<ResponseMessage> getCustomer(@PathVariable Long id){
			logger.info("getCustomerBook layer calling or started");
			if(id==null) {
				logger.warn("id is missing for get book  ");
				logger.debug("getting Customer book: {}",id);
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "id should not be empty"));
			}
			Book customerBookById = bookservice.getCustomerBookById(id);
			if(customerBookById!=null) {
				 logger.info("Fetched {} customersbooks successfully", customerBookById);
		            logger.info("GetCustomerBook controller layer completed");
				return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK,Constant.Success,"customerBooks are avilable in ", customerBookById));

			}
			return null;
		}


}
