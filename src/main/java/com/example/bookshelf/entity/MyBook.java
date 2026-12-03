
package com.example.bookshelf.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "my_books")
public class MyBook {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(unique = true, length = 100)
	private String googleBookId;

	@Column(nullable = false, length = 500)
	private String title;

	@Column(length = 500)
	private String authors;

	@Column(length = 100)
	private String publisher;

	@Column(length = 30)
	private String publishedDate;

	@Column(length = 2000)
	private String description;

	@Column(length = 1000)
	private String thumbnailUrl;

	@Column(length = 20)
	private String status = "未読";

	private Integer rating;

	@Column(length = 2000)
	private String review;

	private LocalDateTime registeredAt = LocalDateTime.now();
}
