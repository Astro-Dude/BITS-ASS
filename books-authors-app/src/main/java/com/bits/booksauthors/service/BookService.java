package com.bits.booksauthors.service;

import com.bits.booksauthors.entity.Book;
import com.bits.booksauthors.exception.ResourceNotFoundException;
import com.bits.booksauthors.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;

    public BookService(BookRepository bookRepository, AuthorService authorService) {
        this.bookRepository = bookRepository;
        this.authorService = authorService;
    }

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAllWithAuthors();
    }

    @Transactional(readOnly = true)
    public List<Object[]> findBookAuthorJoin() {
        return bookRepository.findBookAuthorJoin();
    }

    @Transactional(readOnly = true)
    public Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }

    public Book save(Book book, Long authorId) {
        book.setAuthor(authorService.findById(authorId));
        return bookRepository.save(book);
    }

    public Book update(Long id, Book updated, Long authorId) {
        Book existing = findById(id);
        existing.setTitle(updated.getTitle());
        existing.setIsbn(updated.getIsbn());
        existing.setPublishedYear(updated.getPublishedYear());
        existing.setGenre(updated.getGenre());
        existing.setAuthor(authorService.findById(authorId));
        return bookRepository.save(existing);
    }

    public void deleteById(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }
}
