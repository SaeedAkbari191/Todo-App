package com.app.todoapp.services.impl;

import com.app.todoapp.model.Task;
import com.app.todoapp.repository.TaskRepository;
import com.app.todoapp.services.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    @Override
    public void createTask(String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskRepository.save(task);
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    @Override
    public void toggle(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Task with id " + id + " not found"));
        task.setCompleted(!task.isCompleted());
        taskRepository.save(task);
    }
}
