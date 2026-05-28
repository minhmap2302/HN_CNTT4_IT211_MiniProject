package org.example.miniproject.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.miniproject.entity.Book;
import org.example.miniproject.exeption.BookNotFoundException;
import org.example.miniproject.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {

    private final BookRepository bookRepository;

    public List<Book> getAllBooks() {
        log.debug("Lấy danh sách tất cả sách");
        List<Book> books = bookRepository.findAll();
        log.info("Lấy danh sách sách thành công, số lượng: {}", books.size());
        return books;
    }

    public Book getBookById(Long id) {
        log.debug("Tìm sách theo id: {}", id);

        return bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Không tìm thấy sách với id: {}", id);
                    return new BookNotFoundException(id);
                });
    }

    public Book createBook(Book book) {
        log.debug("Tạo sách mới: {}", book);
        Book savedBook = bookRepository.save(book);
        log.info("Tạo sách thành công: {}", savedBook);
        return savedBook;
    }

    public Book updateBook(Long id, Book book) {
        log.debug("Cập nhật toàn bộ sách id: {}, data: {}", id, book);

        Book existingBook = getBookById(id);

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setCategory(book.getCategory());
        existingBook.setQuantity(book.getQuantity());

        Book updatedBook = bookRepository.save(existingBook);
        log.info("Cập nhật sách thành công: {}", updatedBook);
        return updatedBook;
    }

    public Book patchBook(Long id, Book book) {
        log.debug("Cập nhật một phần sách id: {}, data: {}", id, book);

        Book existingBook = getBookById(id);

        if (book.getTitle() != null) {
            existingBook.setTitle(book.getTitle());
        }

        if (book.getAuthor() != null) {
            existingBook.setAuthor(book.getAuthor());
        }

        if (book.getCategory() != null) {
            existingBook.setCategory(book.getCategory());
        }

        if (book.getQuantity() != null) {
            existingBook.setQuantity(book.getQuantity());
        }

        Book updatedBook = bookRepository.save(existingBook);
        log.info("Patch sách thành công: {}", updatedBook);
        return updatedBook;
    }

    public void deleteBook(Long id) {
        log.debug("Xóa sách id: {}", id);

        Book book = getBookById(id);
        bookRepository.delete(book);

        log.info("Xóa sách thành công id: {}", id);
    }
}