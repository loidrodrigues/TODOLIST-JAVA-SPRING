package com.todoList.todoListApp.controllers;


import com.todoList.todoListApp.model.TodoList;
import com.todoList.todoListApp.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todo")
public class TodoController {


    @Autowired
    private TodoService todoService;

    // controller para pegar todas as terefas
    @GetMapping
    public List<TodoList> findAll(){
        return todoService.getAllTodo();
    }

    // Controller para buscar por id
    @GetMapping("/{id}")
    public ResponseEntity<TodoList> getById(@PathVariable int id){
        TodoList todo = todoService.getById(id);
        if(todo != null){
            return ResponseEntity.ok(todo);
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    //Controller para adicionar uma tarefa
    @PostMapping
    public ResponseEntity<TodoList> createTask(@RequestBody TodoList todo){
        TodoList newUser = todoService.create(todo);
        return ResponseEntity.ok(newUser);
    }

    // controller para remover uma task

    @DeleteMapping("/{id}")
    public ResponseEntity<TodoList> removeTask(@PathVariable int id){
        boolean removed = todoService.removeTask(id);
        if(removed){
            return ResponseEntity.ok().build();
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    // controller para atualizar task
    @PutMapping("/{id}")
    public ResponseEntity<TodoList> upDateTask(@PathVariable int id, @RequestBody TodoList todo){
        TodoList updateTodo = todoService.updateTask(id, todo);
        return ResponseEntity.ok(updateTodo);
    }
}
