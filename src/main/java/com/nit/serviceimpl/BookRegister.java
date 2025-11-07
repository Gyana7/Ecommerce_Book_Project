package com.nit.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.nit.Exception.BookIdNotFoundException;
import com.nit.dto.BookDto;
import com.nit.entity.Book;
import com.nit.repository.IBookRepo;
import com.nit.service.IBookService;
@Service
public class BookRegister implements IBookService {
	@Autowired
	private IBookRepo bookrepo;
	
	@Override
	public Book registerCustomerBook(BookDto book) {
		Book bookregister= new Book();
		try {
			bookregister.setAuthor(book.getAuthor());
			bookregister.setBookName(book.getBookName());
			bookregister.setTitle(book.getTitile());
			bookregister.setPrice(book.getPrice());
			bookrepo.save(bookregister);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bookregister;
	}

	@Override
	@Cacheable(value="book")
	public List<Book> getAllcustomerBooks() {
		List<Book> allbook = bookrepo.findAll();
		System.err.println("get from Db table ");
		return allbook;
	}

	@Override
	public Book getCustomerBookById(Long id) {
		Optional<Book> BookbyId = bookrepo.findById(id);
	
		if(!BookbyId.isPresent()) {
			throw new BookIdNotFoundException("Book id not found");
		}
		return BookbyId.get();
	}

}
