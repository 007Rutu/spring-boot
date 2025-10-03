package com.newfile.code.service;

import com.newfile.code.dto.TodoRequest;
import com.newfile.code.model.Todo;
import com.newfile.code.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TodoService {

    private final TodoRepository repo;

    public TodoService(TodoRepository repo) { this.repo = repo; }

    public List<Todo> findAll() { return repo.findAll(); }

    public Todo findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Todo not found with id " + id));
    }

    public Todo create(TodoRequest req) {
        Todo t = new Todo();
        t.setTitle(req.getTitle());
        t.setCompleted(req.getCompleted() != null ? req.getCompleted() : false);
        return repo.save(t);
    }

    public Todo update(Long id, TodoRequest req) {
        Todo existing = findById(id);
        existing.setTitle(req.getTitle());
        existing.setCompleted(req.getCompleted() != null ? req.getCompleted() : existing.isCompleted());
        return repo.save(existing);
    }

    public void delete(Long id) { repo.deleteById(id); }
}
