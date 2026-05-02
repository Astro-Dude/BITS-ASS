package com.bits.booksauthors.repository;

import com.bits.booksauthors.entity.Author;
import com.bits.booksauthors.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author orwell;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();

        orwell = authorRepository.save(new Author("George Orwell", "British", 1903));
        Author huxley = authorRepository.save(new Author("Aldous Huxley", "British", 1894));

        bookRepository.save(new Book("1984", "ISBN-1984", 1949, "Dystopian", orwell));
        bookRepository.save(new Book("Animal Farm", "ISBN-AF", 1945, "Satire", orwell));
        bookRepository.save(new Book("Brave New World", "ISBN-BNW", 1932, "Dystopian", huxley));
    }

    @Test
    void findAllWithAuthors_returnsAllBooksWithAuthorEagerlyFetched() {
        List<Book> books = bookRepository.findAllWithAuthors();
        assertThat(books).hasSize(3);
        assertThat(books).allSatisfy(b -> assertThat(b.getAuthor()).isNotNull());
    }

    @Test
    void findBookAuthorJoin_returnsProjectedRows() {
        List<Object[]> rows = bookRepository.findBookAuthorJoin();
        assertThat(rows).hasSize(3);
        // Each row has 6 columns: title, isbn, year, genre, authorName, nationality
        assertThat(rows.get(0)).hasSize(6);
    }

    @Test
    void save_persistsBookWithAuthor() {
        Book saved = bookRepository.save(new Book("Homage to Catalonia", "ISBN-HTC", 1938, "Memoir", orwell));
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getAuthor().getName()).isEqualTo("George Orwell");
    }
}
