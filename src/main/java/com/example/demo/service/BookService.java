package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Book;

public interface BookService {
	
	public String upsert(Book book);
	
	public Book getById(Integer bid);
	
	public List<Book> getAllBooks();
	
	public String deleteById(Integer bid);
	
}
