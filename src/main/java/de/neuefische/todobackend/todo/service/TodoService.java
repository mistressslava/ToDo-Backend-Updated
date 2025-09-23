package de.neuefische.todobackend.todo.service;

import de.neuefische.todobackend.todo.dto.NewTodo;
import de.neuefische.todobackend.todo.model.IdService;
import de.neuefische.todobackend.todo.model.Todo;
import de.neuefische.todobackend.todo.model.UpdateTodo;
import de.neuefische.todobackend.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TodoService {

    private final TodoRepository todoRepository;
    private final IdService idService;

    public TodoService(TodoRepository todoRepository, IdService idService) {
        this.todoRepository = todoRepository;
        this.idService = idService;
    }

    public List<Todo> findAllTodos() {
        return todoRepository.findAll();
    }

    public Todo addTodo(NewTodo newTodo) {
        if (newTodo == null || newTodo.description() == null || newTodo.description().isBlank()) {
            throw new IllegalArgumentException("Description must not be blank");
        }
        if (newTodo.status() == null) {
            throw new IllegalArgumentException("Status must not be null");
        }
        String id = idService.randomId();

        Todo todoToSave = new Todo(id, newTodo.description(), newTodo.status());

        return todoRepository.save(todoToSave);
    }

    public Todo updateTodo(UpdateTodo todo, String id) {
        if (todo == null || todo.description() == null || todo.description().isBlank()) {
            throw new IllegalArgumentException("Description must not be blank");
        }
        if (todo.status() == null) {
            throw new IllegalArgumentException("Status must not be null");
        }
        Todo existing = todoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Todo with id %s does not exist".formatted(id)));

        Todo updated = new Todo(existing.id(), todo.description().trim(), todo.status());
        return todoRepository.save(updated);
    }

    public Todo findTodoById(String id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Todo with id: " + id + " not found!"));
    }

    public void deleteTodo(String id) {
        if (!todoRepository.existsById(id)) {
            throw new NoSuchElementException("Todo with id: \" + id + \" not found!");
        }
        todoRepository.deleteById(id);
    }
}
