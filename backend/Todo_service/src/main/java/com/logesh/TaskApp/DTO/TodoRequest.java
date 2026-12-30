package com.logesh.TaskApp.DTO;

import com.logesh.TaskApp.Entity.Priority;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TodoRequest {

    @NotNull(message = "Title cannot be null")
    @Size(min = 3, message = "Title must be at least 3 characters long")
    String title;
    @Size(max = 255, message = "Description must be at most 255 characters long")
    String description;
    Priority priority;
    boolean status;

    public TodoRequest(String title, String description, int priority) {
        this.title = title;
        this.description = description;
        this.priority = Priority.values()[priority];
        this.status = false;
    }

    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }

    public Priority getPriority() {
        return priority;
    }
    public boolean isStatus() {
        return status;
    }
}
