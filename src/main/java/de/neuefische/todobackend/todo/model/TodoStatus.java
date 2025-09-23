package de.neuefische.todobackend.todo.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum TodoStatus {
    OPEN,
    @JsonProperty("IN_PROGRESS")
    IN_PROCESS,
    DONE
}
