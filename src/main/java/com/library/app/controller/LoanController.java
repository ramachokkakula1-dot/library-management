package com.library.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.library.app.entity.Loan;
import com.library.app.service.LoanService;

@RestController
@RequestMapping("/api/loans")
public class LoanController {
	 private final LoanService service;
	    public LoanController(LoanService service) { this.service = service; }

	    @PostMapping("/borrow")
	    public ResponseEntity<Loan> borrow(@RequestParam Long userId, @RequestParam Long bookId) {
	        return ResponseEntity.ok(service.borrow(userId, bookId));
	    }

	    @PostMapping("/return")
	    public ResponseEntity<Loan> returnBook(@RequestParam Long loanId) {
	        return ResponseEntity.ok(service.returnBook(loanId));
	    }

	    @GetMapping("/user/{userId}")
	    public ResponseEntity<List<Loan>> myLoans(@PathVariable Long userId) {
	        return ResponseEntity.ok(service.myLoans(userId));
	    }

	    @GetMapping
	    public ResponseEntity<List<Loan>> getAll() {
	        return ResponseEntity.ok(service.getAll());
	    }
}
