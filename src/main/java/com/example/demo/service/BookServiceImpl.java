package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Book;
import com.example.demo.repo.BookRepository;

@Service
public class BookServiceImpl implements BookService {

	@Autowired
	private BookRepository bookRepository;
	
	
	@Override
	public String upsert(Book book) {
		
		bookRepository.save(book);
		return "Success";
	}

	@Override
	public Book getById(Integer bid) {
		Optional<Book> book=bookRepository.findById(bid);
		
		if(book.isPresent())
		{
			return book.get();
			
		}
		return null;
	}

	@Override
	public List<Book> getAllBooks() {
		return bookRepository.findAll();		
	}

	@Override
	public String deleteById(Integer bid) {
		if(bookRepository.existsById(bid)) {
			bookRepository.deleteById(bid );
			return "deleted successfully";
		}else {
			return "no record found";
		}	
	}

}
