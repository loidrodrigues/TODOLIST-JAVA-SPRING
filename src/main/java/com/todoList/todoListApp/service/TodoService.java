package com.todoList.todoListApp.service;

import com.todoList.todoListApp.model.TodoList;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class TodoService {

    List<TodoList> Todo = new ArrayList<>();
    private int id = 1;

    // Buscar todas as tarefas
    public List<TodoList> getAllTodo(){
        return new ArrayList<>(Todo) ;
    }

    // buscar por id
    public TodoList getById(int id){
        for (TodoList todo: Todo){
            if(todo.getId() == id) {
                return todo;
            }
        }
        return null;
    }

    //Criar uma tarefa
    public TodoList create(TodoList todo){
        todo.setId(id++);
        Todo.add(todo);
        return todo;
    }


    // remover uma trefa
    public boolean removeTask(int id){
        for(TodoList todo: Todo){
            if(todo.getId() == id){
                Todo.remove(todo);
                return true;
            }
        }
        return false;
    }


    // atualizar task por ID
    public TodoList updateTask(int id, TodoList taskUpdate){
        for(int i = 0; i <= Todo.size(); i++){
            TodoList todo = Todo.get(i);
            if(todo.getId() == id){
                taskUpdate.setId(id);
                Todo.set(i, taskUpdate);
                return taskUpdate;
            }
        }
        return null;
    }

}
