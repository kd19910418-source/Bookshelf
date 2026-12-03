package com.example.bookshelf.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bookshelf.entity.MyBook;
import com.example.bookshelf.repository.MyBookRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MyBookService {

	private final MyBookRepository myBookRepository;

	public List<MyBook> getAllBooks() {
		return myBookRepository.findAll();
	}

	@Transactional
	public void saveBook(MyBook book) {
		myBookRepository.save(book);
	}

	@Transactional
	public boolean addGoogleBook(MyBook book) {

		if (book.getGoogleBookId() == null
				|| book.getGoogleBookId().isBlank()) {
			return false;
		}

		if (myBookRepository.existsByGoogleBookId(book.getGoogleBookId())) {
			return false;
		}

		myBookRepository.save(book);
		return true;
	}

	@Transactional
	public void deleteBook(Long id) {
		myBookRepository.deleteById(id);
	}

	public MyBook getBookById(Long id) {
		return myBookRepository.findById(id).orElse(null);
	}
}