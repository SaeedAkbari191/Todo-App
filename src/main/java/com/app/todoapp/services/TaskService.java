package com.app.todoapp.services;

import com.app.todoapp.model.Task;

import java.util.List;

public interface TaskService {
    public List<Task> findAll();

    public void createTask(String title);

    public void deleteTask(Long id);

    void toggle(Long id);
}
