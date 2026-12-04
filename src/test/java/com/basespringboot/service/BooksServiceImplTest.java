package com.basespringboot.service;

import com.basespringboot.dto.BooksRequest;
import com.basespringboot.dto.BooksResponse;
import com.basespringboot.entity.Books;
import com.basespringboot.repository.BooksRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) 
public class BooksServiceImplTest {

    @Mock
    private BooksRepository booksRepository;

    @InjectMocks
    private BooksServiceImpl booksService; 
    private Books book;
    private BooksRequest bookRequest;

    @BeforeEach
    void setUp() {
  
        book = new Books();
        book.setId(1L);
        book.setTitle("Harry Potter");
        book.setAuthor("J.K. Rowling");
        book.setPublicationDate(LocalDate.of(1997, 6, 26));
        book.setIsbn("9782070584628");
        book.setStock(10);

        bookRequest = new BooksRequest();
        bookRequest.setTitle("Harry Potter");
        bookRequest.setAuthor("J.K. Rowling");
        bookRequest.setPublicationDate(LocalDate.of(1997, 6, 26));
        bookRequest.setIsbn("9782070584628");
        bookRequest.setStock(10);
    }


    @Test
    void testCreateBooks_ShouldReturnSavedBook() {
    
        when(booksRepository.save(any(Books.class))).thenReturn(book);

        BooksResponse response = booksService.createBooks(bookRequest);

     
        assertNotNull(response);
        assertEquals("Harry Potter", response.getTitle());
        assertEquals(1L, response.getId());
        
    
        verify(booksRepository, times(1)).save(any(Books.class));
    }

  
    @Test
    void testGetBooksById_ShouldReturnBook() {
  
        when(booksRepository.findById(1L)).thenReturn(Optional.of(book));

      
        BooksResponse response = booksService.getBooksById(1L);

        assertNotNull(response);
        assertEquals("Harry Potter", response.getTitle());
    }

    @Test
    void testGetBooksById_WhenNotFound_ShouldThrowException() {

        when(booksRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            booksService.getBooksById(99L);
        });

        assertTrue(exception.getMessage().contains("Books not found"));
    }

    @Test
    void testDeleteBooks_ShouldCallDelete() {
       
        when(booksRepository.existsById(1L)).thenReturn(true);

        booksService.deleteBooks(1L);

        verify(booksRepository, times(1)).deleteById(1L);
    }
}