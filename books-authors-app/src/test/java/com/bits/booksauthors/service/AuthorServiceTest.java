package com.bits.booksauthors.service;

import com.bits.booksauthors.entity.Author;
import com.bits.booksauthors.exception.ResourceNotFoundException;
import com.bits.booksauthors.repository.AuthorRepository;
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
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    private Author author;

    @BeforeEach
    void setUp() {
        author = new Author("Orwell", "British", 1903);
        author.setId(1L);
    }

    @Test
    void findAll_returnsAll() {
        when(authorRepository.findAll()).thenReturn(List.of(author));
        assertThat(authorService.findAll()).hasSize(1);
    }

    @Test
    void findById_returnsAuthorWhenPresent() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        assertThat(authorService.findById(1L)).isEqualTo(author);
    }

    @Test
    void findById_throwsWhenMissing() {
        when(authorRepository.findById(2L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> authorService.findById(2L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void update_modifiesAuthor() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.save(any(Author.class))).thenAnswer(inv -> inv.getArgument(0));

        Author updates = new Author("Eric Blair", "English", 1903);
        Author updated = authorService.update(1L, updates);

        assertThat(updated.getName()).isEqualTo("Eric Blair");
        assertThat(updated.getNationality()).isEqualTo("English");
    }

    @Test
    void deleteById_callsRepository() {
        when(authorRepository.existsById(1L)).thenReturn(true);
        authorService.deleteById(1L);
        verify(authorRepository).deleteById(1L);
    }
}
