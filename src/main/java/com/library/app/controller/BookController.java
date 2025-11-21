package com.library.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.library.app.entity.Book;
import com.library.app.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {
	private final BookService service;
	public BookController(BookService service) {
		this.service = service;
	}
	@GetMapping("/all")
	public List<Book> list() {
		return service.listAll();
	}
	@GetMapping("/{id}")
	public Book get(@PathVariable Long id) {
		return service.get(id);
	}
	@PostMapping("/info")
	public ResponseEntity<Book> create(@RequestBody Book b) {
		System.out.println("in book controller info creation in library data::");
		return ResponseEntity.ok(service.create(b));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody Book b) {
		return ResponseEntity.ok(service.update(id, b));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}
