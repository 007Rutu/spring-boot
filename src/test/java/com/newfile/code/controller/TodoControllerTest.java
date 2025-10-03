package com.newfile.code.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.newfile.code.dto.TodoRequest;
import com.newfile.code.model.Todo;
import com.newfile.code.repository.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class TodoControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private TodoRepository repo;

    @Autowired
    private ObjectMapper mapper;

    @BeforeEach
    public void setup() {
        repo.deleteAll();
        repo.save(new Todo("one", false));
        repo.save(new Todo("two", true));
    }

    @Test
    public void testGetAll() throws Exception {
        mvc.perform(get("/api/todos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    public void testCreateValidation() throws Exception {
        TodoRequest req = new TodoRequest("", false);
        mvc.perform(post("/api/todos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isBadRequest());
    }
}
