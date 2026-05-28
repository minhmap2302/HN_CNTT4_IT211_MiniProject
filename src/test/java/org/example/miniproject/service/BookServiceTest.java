package org.example.miniproject.service;

import org.example.miniproject.entity.Book;
import org.example.miniproject.exeption.BookNotFoundException;
import org.example.miniproject.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void getAllBooks_returnList() {
        List<Book> books = List.of(
                new Book(1L, "Java", "Author A", "IT", 10),
                new Book(2L, "Spring", "Author B", "IT", 5)
        );

        when(bookRepository.findAll()).thenReturn(books);

        List<Book> result = bookService.getAllBooks();

        assertEquals(2, result.size());
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void getBookById_found() {
        Book book = new Book(1L, "Java", "Author A", "IT", 10);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Book result = bookService.getBookById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Java", result.getTitle());
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void getBookById_notFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> bookService.getBookById(99L));

        verify(bookRepository, times(1)).findById(99L);
    }

    @Test
    void createBook_success() {
        Book book = new Book(null, "Java", "Author A", "IT", 10);
        Book savedBook = new Book(1L, "Java", "Author A", "IT", 10);

        when(bookRepository.save(book)).thenReturn(savedBook);

        Book result = bookService.createBook(book);

        assertEquals(1L, result.getId());
        assertEquals("Java", result.getTitle());
        verify(bookRepository, times(1)).save(book);
    }

    @Test
    void deleteBook_notFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> bookService.deleteBook(99L));

        verify(bookRepository, times(1)).findById(99L);
        verify(bookRepository, never()).delete(any(Book.class));
    }
}