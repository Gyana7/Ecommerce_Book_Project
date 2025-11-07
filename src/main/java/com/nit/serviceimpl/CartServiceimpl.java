package com.nit.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.nit.Exception.BookIdNotFoundException;
import com.nit.Exception.CartIdNotfoundException;
import com.nit.Exception.CustomerIdNotFoundException;
import com.nit.entity.AddToCartEntity;
import com.nit.entity.Book;
import com.nit.entity.Customer;
import com.nit.repository.IBookRepo;
import com.nit.repository.ICartToartRepo;
import com.nit.repository.ICustomerRepo;
import com.nit.service.ICartService;
@Service
public class CartServiceimpl implements ICartService {
	@Autowired
	private ICartToartRepo cartrepo;
	@Autowired
	private IBookRepo bookrepo;
	@Autowired
	private ICustomerRepo custrepo;

	@Override
	public AddToCartEntity addToCart(Integer customerid, Long bookid, Integer quantity) {
		
		Customer Customer = custrepo.findById(customerid).orElseThrow(()-> 
					new CustomerIdNotFoundException("customer id not found "));
		
		Book book = bookrepo.findById(bookid).orElseThrow(()-> 
				new BookIdNotFoundException("book id not found"));
		
		AddToCartEntity cartitem= cartrepo.findByCustomerAndBook(Customer, book);
		
		if(cartitem!=null) {
			cartitem.setQuantity(cartitem.getQuantity()+quantity);
		}else {
			cartitem = new AddToCartEntity(quantity,Customer,book);
		}
		cartitem.setTotalprice(cartitem.getQuantity() * book.getPrice());
		
		
		AddToCartEntity cartToAdd = cartrepo.save(cartitem);
		return cartToAdd;
	}

	@Override
	public void removeItemsTocart(Integer cartid,Integer quantity) {
	
		 AddToCartEntity cartItem = cartrepo.findById(cartid)
			        .orElseThrow(() -> new CartIdNotfoundException("Cart ID not found: " + cartid));
	
	
	int currentquantity= cartItem.getQuantity();
	if(cartItem != null) {
		
		if(currentquantity>=quantity) {
			// reduce quantity and update total price
			cartItem.setQuantity(currentquantity-quantity);	
			cartItem.setTotalprice(cartItem.getBook().getPrice() *cartItem.getQuantity() );
			cartrepo.save(cartItem);
		}else if(quantity<=0) {
			
			throw new IllegalArgumentException("Quantity must be greater than 0");
		}else {
			cartrepo.deleteById(cartid);
		}
	}

	}

	@Override
	@Cacheable(value="cart item")
	public List<AddToCartEntity> getAllCartDetails() {
		System.err.println("for Retrive databse hit firsttime");
		List<AddToCartEntity> catlist = cartrepo.findAll();
		return catlist;
	}

}
