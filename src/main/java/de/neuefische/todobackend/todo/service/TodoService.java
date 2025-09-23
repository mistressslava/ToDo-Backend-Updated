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
    private final ChatGPTService chatGPTService;

    public TodoService(TodoRepository todoRepository, IdService idService, ChatGPTService chatGPTService) {
        this.todoRepository = todoRepository;
        this.idService = idService;
        this.chatGPTService = chatGPTService;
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

        String checkedDescription = chatGPTService.checkSpelling(newTodo.description());
        Todo todoToSave = new Todo(id, checkedDescription, newTodo.status());

        return todoRepository.save(todoToSave);
    }

    public Todo updateTodo(UpdateTodo todo, String id) {
        if (todo == null || todo.description() == null || todo.description().isBlank()) {
            throw new IllegalArgumentException("Description must not be blank");
        }
        if (todo.status() == null) {
            throw new IllegalArgumentException("Status must not be null");
        }

        String checkedDescription = chatGPTService.checkSpelling(todo.description());

        Todo updated = new Todo(id, checkedDescription, todo.status());
        return todoRepository.save(updated);
    }

    public Todo findTodoById(String id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Todo with id: " + id + " not found!"));
    }

    public void deleteTodo(String id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Todo with id: " + id + " not found!"));
        todoRepository.delete(todo);
    }
}
