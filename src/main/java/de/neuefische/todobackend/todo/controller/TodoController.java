package de.neuefische.todobackend.todo.controller;

import de.neuefische.todobackend.todo.dto.NewTodo;
import de.neuefische.todobackend.todo.model.Todo;
import de.neuefische.todobackend.todo.model.UpdateTodo;
import de.neuefische.todobackend.todo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/todo")
public class TodoController {

    private final TodoService todoService;

    @Autowired
    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public ResponseEntity<List<Todo>> getAllTodos() {
        List<Todo> todos = todoService.findAllTodos();
        if(todos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(todos);
    }

    @GetMapping("/{id}")
    public Todo getTodoById(@PathVariable String id) {
        return todoService.findTodoById(id);
    }

    @PostMapping
    public ResponseEntity<Todo> postTodo(@RequestBody NewTodo newTodo) {
        Todo created = todoService.addTodo(newTodo);
        return ResponseEntity.created(URI.create("/api/todo" + created.id())).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Todo> putTodo(@RequestBody UpdateTodo todo, @PathVariable String id) {
        Todo updated = todoService.updateTodo(todo, id);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable String id) {
        todoService.deleteTodo(id);
    }
}
