package com.library.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.library.app.entity.Book;
import com.library.app.exceptions.NotFoundException;
import com.library.app.repo.BookRepository;

@Service
public class BookService {
	private final BookRepository repo;

	public BookService(BookRepository repo) {
		this.repo = repo;
	}

	public List<Book> listAll() {
		return repo.findAll();
	}

	public Book get(Long id) {
		return repo.findById(id).orElseThrow(() -> new NotFoundException("Book not found: " + id));
	}

	public Book create(Book b) {
		System.out.println("Book Service:: craete()");
		return repo.save(b);
	}

	public Book update(Long id, Book update) {
		Book b = get(id);
		b.setTitle(update.getTitle());
		b.setAuthor(update.getAuthor());
		b.setAvailable(update.isAvailable());
		return repo.save(b);
	}

	public void delete(Long id) {
		repo.deleteById(id);
	}
}
