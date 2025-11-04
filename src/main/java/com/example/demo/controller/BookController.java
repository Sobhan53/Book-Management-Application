package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Book;
import com.example.demo.service.BookService;

@RestController
public class BookController {

	@Autowired
	private BookService bookService;
	
	@PostMapping("/book")
	public ResponseEntity<String> createBook(@RequestBody Book book){
		String status = bookService.upsert(book);
		return new ResponseEntity<>(status,HttpStatus.CREATED);
	}
	
	@GetMapping("/book/{bid}")
	public ResponseEntity<Book> getBook(@PathVariable Integer bid){
		Book book = bookService.getById(bid);
		return new ResponseEntity<>(book,HttpStatus.FOUND);
	}
	
	@GetMapping("/books")
	public ResponseEntity<List<Book>> GetAllBook(){
		List<Book>books =bookService.getAllBooks();
		return new ResponseEntity<>(books,HttpStatus.OK);
	}
	@PutMapping("/book")
	public ResponseEntity<String> updatebook(@RequestBody Book book){
		String status = bookService.upsert(book);
		return new ResponseEntity<>(status,HttpStatus.CREATED);
	}
	@DeleteMapping("/book/{bid}")
	
	public ResponseEntity<String> deleteById(@PathVariable Integer bid){
		String msg = bookService.deleteById(bid);
		return new ResponseEntity<>(msg,HttpStatus.OK);
	}
}









