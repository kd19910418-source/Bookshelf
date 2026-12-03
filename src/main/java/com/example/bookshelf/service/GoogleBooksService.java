
package com.example.bookshelf.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.bookshelf.dto.BookDto;

import tools.jackson.databind.JsonNode;

@Service
public class GoogleBooksService {

	private final RestClient restClient;
	private final String apiKey;

	public GoogleBooksService(
			@Value("${google.books.api-key:}") String apiKey) {

		this.apiKey = apiKey;

		this.restClient = RestClient.builder()
				.baseUrl("https://www.googleapis.com/books/v1")
				.build();
	}

	public List<BookDto> searchBooks(String keyword) {

		List<BookDto> books = new ArrayList<>();

		JsonNode response = restClient.get()
				.uri(uriBuilder -> {
					var builder = uriBuilder
							.path("/volumes")
							.queryParam("q", keyword)
							.queryParam("maxResults", 20)
							.queryParam("printType", "books");

					if (apiKey != null && !apiKey.isBlank()) {
						builder.queryParam("key", apiKey);
					}

					return builder.build();
				})
				.retrieve()
				.body(JsonNode.class);

		if (response == null || !response.path("items").isArray()) {
			return books;
		}

		for (JsonNode item : response.path("items")) {

			JsonNode info = item.path("volumeInfo");

			BookDto book = new BookDto();

			book.setId(getText(item, "id", ""));
			book.setTitle(getText(info, "title", "タイトル不明"));

			JsonNode authors = info.path("authors");

			if (authors.isArray()) {
				List<String> authorList = new ArrayList<>();

				for (JsonNode author : authors) {
					authorList.add(author.asString());
				}

				book.setAuthors(String.join(", ", authorList));
			} else {
				book.setAuthors("著者不明");
			}

			book.setPublisher(getText(info, "publisher", "出版社不明"));
			book.setPublishedDate(getText(info, "publishedDate", ""));
			book.setDescription(getText(info, "description", ""));

			String thumbnail = info.path("imageLinks")
					.path("thumbnail")
					.asString("");

			book.setThumbnailUrl(
					thumbnail.replace("http://", "https://"));

			books.add(book);
		}

		return books;
	}

	private String getText(
			JsonNode node,
			String field,
			String defaultValue) {

		return node.path(field).asString(defaultValue);
	}
}
