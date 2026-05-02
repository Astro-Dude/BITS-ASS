package com.bits.booksauthors.service;

import com.bits.booksauthors.entity.Author;
import com.bits.booksauthors.entity.Book;
import com.bits.booksauthors.exception.ResourceNotFoundException;
import com.bits.booksauthors.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorService authorService;

    @InjectMocks
    private BookService bookService;

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        author = new Author("Orwell", "British", 1903);
        author.setId(1L);
        book = new Book("1984", "ISBN-1984", 1949, "Dystopian", author);
        book.setId(10L);
    }

    @Test
    void findAll_delegatesToRepository() {
        when(bookRepository.findAllWithAuthors()).thenReturn(List.of(book));
        List<Book> result = bookService.findAll();
        assertThat(result).containsExactly(book);
        verify(bookRepository).findAllWithAuthors();
    }

    @Test
    void findById_returnsBookWhenPresent() {
        when(bookRepository.findById(10L)).thenReturn(Optional.of(book));
        assertThat(bookService.findById(10L)).isEqualTo(book);
    }

    @Test
    void findById_throwsWhenMissing() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> bookService.findById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void save_setsAuthorAndPersists() {
        when(authorService.findById(1L)).thenReturn(author);
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Book newBook = new Book("Animal Farm", "ISBN-AF", 1945, "Satire", null);
        Book saved = bookService.save(newBook, 1L);

        assertThat(saved.getAuthor()).isEqualTo(author);
        verify(bookRepository).save(newBook);
    }

    @Test
    void update_modifiesExistingBook() {
        when(bookRepository.findById(10L)).thenReturn(Optional.of(book));
        when(authorService.findById(1L)).thenReturn(author);
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Book updates = new Book("1984 Revised", "ISBN-1984-2", 2020, "Dystopian", null);
        Book updated = bookService.update(10L, updates, 1L);

        assertThat(updated.getTitle()).isEqualTo("1984 Revised");
        assertThat(updated.getPublishedYear()).isEqualTo(2020);
        verify(bookRepository).save(book);
    }

    @Test
    void deleteById_throwsWhenMissing() {
        when(bookRepository.existsById(42L)).thenReturn(false);
        assertThatThrownBy(() -> bookService.deleteById(42L))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(bookRepository, never()).deleteById(any());
    }
}
