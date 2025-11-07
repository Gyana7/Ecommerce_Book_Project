package com.nit.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.nit.entity.AddToCartEntity;

import com.nit.model.ResponseMessage;
import com.nit.service.ICartService;
import com.nit.utility.Constant;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@Controller
public class AddToCartController {

	@Autowired
	private ICartService cartservice;

	@PostMapping("/addtocart")

	@Operation(summary = "Post Customer", description = "add ToCart product")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "Add ToCart successfully"),
			@ApiResponse(responseCode = "400", description = "Badrequest"),
			@ApiResponse(responseCode = "500", description = "Internal server Error"),

	})
	public ResponseEntity<ResponseMessage> AddItemsToCart(@RequestParam Integer customerid, @RequestParam Long Bookid,
			@RequestParam Integer quantity) {

		if (customerid == null || Bookid == null || quantity == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed,
							"customerid, Bookid and quantity can not be empty"));
		}
		AddToCartEntity cartitem = cartservice.addToCart(customerid, Bookid, quantity);

		if (cartitem != null) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constant.Success,
					"items add to cart sucessfully", cartitem));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
					HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "items add to cart failed", cartitem));
		}

	}

	@DeleteMapping("/removeToCart/{id}")
	@Operation(summary = "remove items", description = "Remove items from Cart")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "Remove items fromCart successfully"),
			@ApiResponse(responseCode = "400", description = "Badrequest"),
			@ApiResponse(responseCode = "500", description = "Internal server Error"),

	})
	public ResponseEntity<ResponseMessage> removeToCart(@PathVariable Integer id, @RequestParam Integer quantity) {

		if (id == null || id == 0 || quantity == null || quantity == 0) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(
					HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, " Quantity and Id should not be empty or 0"));
		}

		cartservice.removeItemsTocart(id, quantity);

		return ResponseEntity.status(HttpStatus.OK).body(
				new ResponseMessage(HttpURLConnection.HTTP_OK, Constant.Success, "Items are removed sucessfully"));
	}

	@GetMapping("/getallCartDetails")
	@Operation(summary = "retrive all items", description = "retrive items from Cart")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "retrive items fromCart successfully"),
			@ApiResponse(responseCode = "400", description = "Badrequest"),
			@ApiResponse(responseCode = "500", description = "Internal server Error"),

	})
	public ResponseEntity<ResponseMessage> FindallCartDetails() {
		List<AddToCartEntity> allCartDetails = cartservice.getAllCartDetails();
		if (!allCartDetails.isEmpty()) {
			return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK,
					Constant.Success, "All cart detils are retive secessfully", allCartDetails));
		}

		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constant.Failed, "cart are empty"));
	}
	
//	
//	@PutMapping("/upadteCart/{cartid}")
//	public ResponseEntity<ResponseMessage> UpdateCartDetailsById(@PathVariable Integer cartid){
//		return"";
//	}

}
