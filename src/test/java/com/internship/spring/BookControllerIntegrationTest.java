package com.internship.spring;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.internship.spring.model.Book;
import com.internship.spring.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration test for BookController REST endpoints.
 *
 * @AutoConfigureMockMvc creates a MockMvc that exercises the full HTTP stack
 * (DispatcherServlet, filters, converters) without starting a real TCP server.
 *
 * @Transactional ensures each test starts with a clean database state.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class BookControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Book savedBook;

    @BeforeEach
    void setUp() {
        savedBook = bookRepository.save(
            new Book("Spring in Action", "Craig Walls", "978-1617294945",
                    LocalDate.of(2018, 10, 1), "Technology"));
    }

    @Test
    void getAll_returns200WithBookList() throws Exception {
        mockMvc.perform(get("/api/books"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))))
               .andExpect(jsonPath("$[0].title", notNullValue()));
    }

    @Test
    void getById_existingBook_returns200() throws Exception {
        mockMvc.perform(get("/api/books/{id}", savedBook.getId()))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.title", is("Spring in Action")))
               .andExpect(jsonPath("$.author", is("Craig Walls")));
    }

    @Test
    void getById_nonExistentId_returns404() throws Exception {
        mockMvc.perform(get("/api/books/{id}", 99999L))
               .andExpect(status().isNotFound());
    }

    @Test
    void createBook_returns201WithSavedBook() throws Exception {
        Book newBook = new Book("Clean Architecture", "Robert C. Martin",
                "978-0134494166", LocalDate.of(2017, 9, 20), "Technology");

        mockMvc.perform(post("/api/books")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(newBook)))
               .andExpect(status().isCreated())
               .andExpect(jsonPath("$.id", notNullValue()))
               .andExpect(jsonPath("$.title", is("Clean Architecture")));
    }

    @Test
    void updateBook_returns200WithUpdatedData() throws Exception {
        savedBook.setTitle("Spring in Action (Updated)");

        mockMvc.perform(put("/api/books/{id}", savedBook.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(savedBook)))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.title", is("Spring in Action (Updated)")));
    }

    @Test
    void deleteBook_returns204() throws Exception {
        mockMvc.perform(delete("/api/books/{id}", savedBook.getId()))
               .andExpect(status().isNoContent());

        // Verify it's gone
        mockMvc.perform(get("/api/books/{id}", savedBook.getId()))
               .andExpect(status().isNotFound());
    }

    @Test
    void searchByAuthor_returnsMatchingBooks() throws Exception {
        mockMvc.perform(get("/api/books").param("author", "Craig"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$[0].author", containsString("Craig")));
    }
}
