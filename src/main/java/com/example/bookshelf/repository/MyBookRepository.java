package com.example.bookshelf.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bookshelf.entity.MyBook;

public interface MyBookRepository extends JpaRepository<MyBook, Long> {

	boolean existsByGoogleBookId(String googleBookId);

}