
package com.example.bookshelf.dto;

import lombok.Data;

@Data
public class BookDto {

	private String id;
	private String title;
	private String authors;
	private String publisher;
	private String publishedDate;
	private String description;
	private String thumbnailUrl;
}
