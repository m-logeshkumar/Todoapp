package com.logesh.TaskApp.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;

import com.logesh.TaskApp.Service.Todoservice;
import com.logesh.TaskApp.DTO.TodoRequest;
import com.logesh.TaskApp.Entity.Todo;
import java.util.List;


@RestController
@RequestMapping("/api/todos")

public class TodoController {
    private final Todoservice todoService;

    public TodoController(Todoservice todoService) {
        this.todoService = todoService;
    }

    @PostMapping("/create")
    public ResponseEntity<String> createTodo(@Valid @RequestBody TodoRequest todoRequest) {
        todoService.createTodo(todoRequest);
        return ResponseEntity.ok("Todo created successfully");
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable Long id) {
        Todo todo = todoService.getTodoById(id);
        if (todo != null) {
            return ResponseEntity.ok(todo);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/findall")
    public List<Todo> getAllTodos() {
        return todoService.getAllTodos();
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<String> updateTodo(@Valid @PathVariable Long id) {
        Todo todo = todoService.updateTodoById(id);
        if (todo != null) {
            return ResponseEntity.ok("Todo updated successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteTodo(@Valid @PathVariable Long id) {
        todoService.deleteTodoById(id);
        return ResponseEntity.ok("Todo deleted successfully");
    }

}