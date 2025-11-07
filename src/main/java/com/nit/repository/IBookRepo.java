package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nit.entity.Book;
@Repository
public interface IBookRepo extends JpaRepository<Book, Long> {

}
