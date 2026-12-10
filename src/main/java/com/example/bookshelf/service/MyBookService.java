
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

    // 本棚一覧取得
    public List<MyBook> getAllBooks() {
        return myBookRepository.findAll();
    }

    // Google Booksから書籍を追加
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

    // 書籍削除
    @Transactional
    public void deleteBook(Long id) {
        myBookRepository.deleteById(id);
    }

    // 書籍をIDで取得
    public MyBook getBookById(Long id) {
        return myBookRepository.findById(id).orElse(null);
    }

    // 読書情報を更新
    @Transactional
    public void updateReadingInfo(Long id, String status, Integer rating, String review) {

        MyBook book = myBookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("書籍が見つかりません。"));

        book.setStatus(status);
        book.setRating(rating);
        book.setReview(review);

        myBookRepository.save(book);
    }
}
