package com.library.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.library.app.entity.Book;
import com.library.app.entity.Loan;
import com.library.app.entity.User;
import com.library.app.exceptions.BadRequestException;
import com.library.app.exceptions.NotFoundException;
import com.library.app.repo.BookRepository;
import com.library.app.repo.LoanRepository;
import com.library.app.repo.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class LoanService {
	private final LoanRepository loanRepo;
	private final BookRepository bookRepo;
	private final UserRepository userRepo;

	public LoanService(LoanRepository loanRepo, BookRepository bookRepo, UserRepository userRepo) {
		this.loanRepo = loanRepo;
		this.bookRepo = bookRepo;
		this.userRepo = userRepo;
	}

	@Transactional
	public Loan borrow(Long userId, Long bookId) {
		User user = userRepo.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
		Book book = bookRepo.findById(bookId).orElseThrow(() -> new NotFoundException("Book not found"));
		if (!book.isAvailable())
			throw new BadRequestException("Book not available");
		book.setAvailable(false);
		bookRepo.save(book);
		Loan loan = new Loan();
		loan.setUser(user);
		loan.setBook(book);
		return loanRepo.save(loan);
	}

	@Transactional
	public Loan returnBook(Long loanId) {
		Loan loan = loanRepo.findById(loanId).orElseThrow(() -> new NotFoundException("Loan not found"));
		if (loan.getReturnedAt() != null)
			throw new BadRequestException("Already returned");
		loan.setReturnedAt(java.time.LocalDateTime.now());
		Book book = loan.getBook();
		book.setAvailable(true);
		bookRepo.save(book);
		return loanRepo.save(loan);
	}

	public List<Loan> myLoans(Long userId) {
		return loanRepo.findByUserId(userId);
	}

	public List<Loan> getAll() {
		return loanRepo.findAll();
	}
}
