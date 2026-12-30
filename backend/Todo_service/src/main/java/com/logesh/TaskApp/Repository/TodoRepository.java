package com.logesh.TaskApp.Repository;

import com.logesh.TaskApp.Entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    public Todo findById(long id);
}
