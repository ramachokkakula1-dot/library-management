package com.library.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.library.app.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

}
