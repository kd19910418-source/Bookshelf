
package com.example.bookshelf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.bookshelf.entity.MyBook;
import com.example.bookshelf.service.GoogleBooksService;
import com.example.bookshelf.service.MyBookService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class BookController {

    private final MyBookService myBookService;
    private final GoogleBooksService googleBooksService;

    // 本棚一覧
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("books", myBookService.getAllBooks());
        return "index";
    }

    // Google Books検索画面
    @GetMapping("/books/search")
    public String searchBooks(
            @RequestParam(required = false) String keyword,
            Model model) {

        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute(
                    "books", googleBooksService.searchBooks(keyword));
        }

        model.addAttribute("keyword", keyword);
        return "search";
    }

    // 検索結果から本棚に追加
    @PostMapping("/books/from-search")
    public String addFromSearch(
            @ModelAttribute MyBook book,
            @RequestParam String keyword,
            RedirectAttributes redirectAttributes) {

        boolean added = myBookService.addGoogleBook(book);

        if (added) {
            redirectAttributes.addFlashAttribute(
                    "successMessage", "本棚に追加しました！");
        } else {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", "この本は既に本棚に登録されています。");
        }

        redirectAttributes.addAttribute("keyword", keyword);
        return "redirect:/books/search";
    }

    // 書籍編集画面
    @GetMapping("/books/{id}/edit")
    public String editBook(
            @PathVariable Long id,
            Model model) {

        MyBook book = myBookService.getBookById(id);

        if (book == null) {
            return "redirect:/";
        }

        model.addAttribute("book", book);
        return "book-edit";
    }

    // 読書情報の更新
    @PostMapping("/books/{id}/edit")
    public String updateBook(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam(required = false) Integer rating,
            @RequestParam(required = false) String review,
            RedirectAttributes redirectAttributes) {

        myBookService.updateReadingInfo(id, status, rating, review);

        redirectAttributes.addFlashAttribute(
                "successMessage", "読書情報を更新しました！");

        return "redirect:/";
    }

    // 本の削除
    @PostMapping("/books/{id}/delete")
    public String deleteBook(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        myBookService.deleteBook(id);

        redirectAttributes.addFlashAttribute(
                "successMessage", "書籍を削除しました！");

        return "redirect:/";
    }
}
