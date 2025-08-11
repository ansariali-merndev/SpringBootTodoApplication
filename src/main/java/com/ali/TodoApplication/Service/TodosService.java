package com.ali.TodoApplication.Service;

import com.ali.TodoApplication.DTO.TodosDTO;
import com.ali.TodoApplication.Entity.Todo;
import com.ali.TodoApplication.Repository.TodosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodosService {

    @Autowired
    private TodosRepository repository;

    public TodosDTO createTodo(TodosDTO dto) {
        Todo todo = new Todo(null, dto.getTask(), false, null);
        Todo saved = repository.save(todo);
        return new TodosDTO(saved.getId(), saved.getTask(), saved.isPending(), saved.getCreatedAt());
    }

    public List<Todo> getAllTodo() {
        return repository.findAll();
    }

    public TodosDTO getTodoById(Long id) {
        Optional<Todo> todo = repository.findById(id);

        if(todo.isPresent()) {
            Todo t = todo.get();
            return new TodosDTO(t.getId(), t.getTask(), t.isPending(), t.getCreatedAt());
        } else {
            throw new RuntimeException("Todo Not found with Id" + id);
        }
    }

    public TodosDTO updateTodosPending(Long id, boolean pending) {
        Optional<Todo> optionalTodo = repository.findById(id);
        if(optionalTodo.isPresent()) {
            Todo todo = optionalTodo.get();
            todo.setPending(pending);
            Todo updated = repository.save(todo);
            return new TodosDTO(updated.getId(), updated.getTask(), updated.isPending(), updated.getCreatedAt());
        } else {
            throw new RuntimeException("Not found");
        }
    }

    public TodosDTO updateTodos(TodosDTO dto) {
        Optional<Todo> optionalTodo = repository.findById(dto.getId());

        if(optionalTodo.isPresent()) {
            Todo todo = optionalTodo.get();
            todo.setPending(dto.isPending());
            todo.setTask(dto.getTask());
            Todo updated = repository.save(todo);
            return new TodosDTO(updated.getId(), updated.getTask(), updated.isPending(), updated.getCreatedAt());
        } else {
            throw new RuntimeException("Wrong Id");
        }
    }

    public TodosDTO deleteTodo (Long id) {
        Optional<Todo> optionalTodo = repository.findById(id);
        if(optionalTodo.isPresent()) {
            Todo todo = optionalTodo.get();
            repository.deleteById(id);
            return new TodosDTO(todo.getId(), todo.getTask(), todo.isPending(), todo.getCreatedAt());
        } else {
            throw new RuntimeException("Id is not found");
        }
    }
}
