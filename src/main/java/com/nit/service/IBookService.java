package com.nit.service;

import java.util.List;

import com.nit.dto.BookDto;
import com.nit.entity.Book;

public interface IBookService {

	Book registerCustomerBook(BookDto book);

	List<Book> getAllcustomerBooks();

	Book getCustomerBookById(Long id);

}
