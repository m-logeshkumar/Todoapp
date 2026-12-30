package com.logesh.TaskApp.Service;

import com.logesh.TaskApp.Entity.Todo;
import com.logesh.TaskApp.DTO.TodoRequest;
import com.logesh.TaskApp.Repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Todoservice {
    @Autowired
    private TodoRepository todoRepository;

    public void createTodo(TodoRequest todoRequest) {
        Todo todo = new Todo(todoRequest.getTitle(), todoRequest.getDescription(), todoRequest.getPriority(), todoRequest.isStatus());
        todoRepository.save(todo);
    }

    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    public Todo getTodoById(Long id) {
        return todoRepository.findById(id).orElse(null);
    }

    public Todo updateTodoById(Long id){
        Todo todo=todoRepository.findById(id).orElse(null);
        todo.setStatus(true);
        return todoRepository.save(todo);
    }

    public void deleteTodoById(long id){
        Todo todo=todoRepository.findById(id);
        if (todo != null) {
            todoRepository.delete(todo);
        }
    }

}
