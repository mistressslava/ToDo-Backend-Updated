package de.neuefische.todobackend.todo.dto;

import de.neuefische.todobackend.todo.model.TodoStatus;

public record NewTodo(
        String description,
        TodoStatus status
) {
}
