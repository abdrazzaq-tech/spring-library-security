package com.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.entity.Book;
import com.exceptions.ResourceNotFound;
import com.repo.BookRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {

    private final BookRepository bookRepository;

    public Book addBook(Book book) {
        log.info("Adding new book: {}", book.getTitle());
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        log.info("Fetching all books from library");
        return bookRepository.findAll();
    }

	public Book getBookById(long id) {
		// TODO Auto-generated method stub
		log.info("fetch book by id:{}", id);
		return bookRepository.findById(id).orElseThrow(()->new ResourceNotFound("book with id doesnt exists"));
		
	}
    
    
}
