package com.newfile.code.controller;

import com.newfile.code.dto.TodoRequest;
import com.newfile.code.dto.TodoResponse;
import com.newfile.code.model.Todo;
import com.newfile.code.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

//Added CORS configuration
@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "http://localhost:3000")
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) { this.service = service; }

    private TodoResponse toResponse(Todo t) {
        return new TodoResponse(t.getId(), t.getTitle(), t.isCompleted());
    }

    @GetMapping
    public List<TodoResponse> all() {
        return service.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TodoResponse> get(@PathVariable Long id) {
        try {
            Todo t = service.findById(id);
            return ResponseEntity.ok(toResponse(t));
        } catch (Exception ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<TodoResponse> create(@Valid @RequestBody TodoRequest req) {
        Todo created = service.create(req);
        return ResponseEntity.created(URI.create("/api/todos/" + created.getId())).body(toResponse(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TodoResponse> update(@PathVariable Long id, @Valid @RequestBody TodoRequest req) {
        try {
            Todo updated = service.update(id, req);
            return ResponseEntity.ok(toResponse(updated));
        } catch (Exception ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
