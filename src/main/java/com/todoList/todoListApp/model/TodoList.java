package com.todoList.todoListApp.model;

public class TodoList {
    private int id;
    private String name;
    private String description;
    private boolean isDone = false;



    public TodoList(){

    }
    public TodoList(int id, String name, String description, boolean isDone){
        this.id = id;
        this.name = name;
        this.description = description;
        this.isDone = isDone;
    }

    // getters
    public int getId() {
        return id;
    }

    public String getName(){
        return name;
    }

    public String getDescription(){
        return  description;
    }
    public boolean getIsDone(){
        return isDone;
    }


    // setters
    public void setId(int id){
        this.id = id;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public void setDone(boolean isDone){
        this.isDone = isDone;
    }
}
