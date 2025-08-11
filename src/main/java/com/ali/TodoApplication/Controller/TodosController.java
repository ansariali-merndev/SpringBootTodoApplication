package com.ali.TodoApplication.Controller;

import com.ali.TodoApplication.DTO.TodosDTO;
import com.ali.TodoApplication.Entity.Todo;
import com.ali.TodoApplication.Service.TodosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TodosController {

    @Autowired
    private TodosService todosService;

    @GetMapping("/")
    public String Home () {
        return "Welcome back Spring boot Application";
    }

    @PostMapping("/todos")
    public TodosDTO addTodo (@RequestBody TodosDTO todosDTO) {
        return todosService.createTodo(todosDTO);
    }

    @GetMapping("/todos")
    public List<Todo> getTodo () {
        return todosService.getAllTodo();
    }

    @GetMapping("/id/{id}")
    public TodosDTO getTodo(@PathVariable Long id){
        return todosService.getTodoById(id);
    }

    @PatchMapping("/id/{id}")
    public TodosDTO patchTodo(@PathVariable Long id, @RequestBody TodosDTO todosDTO) {
        return todosService.updateTodosPending(id, todosDTO.isPending());
    }

    @PutMapping("/id")
    public TodosDTO updateTodo(@RequestBody TodosDTO dto) {
        return todosService.updateTodos(dto);
    }

    @DeleteMapping("/id")
    public TodosDTO deleteTodo(@RequestBody TodosDTO dto) {
        return todosService.deleteTodo(dto.getId());
    }
}
