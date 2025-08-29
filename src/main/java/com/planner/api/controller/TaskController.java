package com.planner.api.controller;

import com.planner.api.dto.TaskRequestDTO;
import com.planner.api.model.Task;
import com.planner.api.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:3000") // Allows your React app to connect
public class TaskController {

    @Autowired
    private TaskService taskService;

    /**
     * API Endpoint to get all tasks.
     * METHOD: GET
     * URL: http://localhost:8080/api/tasks
     */
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    /**
     * API Endpoint to create a new task.
     * Accepts a TaskRequestDTO in the request body.
     * METHOD: POST
     * URL: http://localhost:8080/api/tasks
     */
    @PostMapping
    public Task createTask(@RequestBody TaskRequestDTO taskDTO) {
        return taskService.createTask(taskDTO);
    }

    /**
     * API Endpoint to update an existing task.
     * Accepts a TaskRequestDTO in the request body.
     * METHOD: PUT
     * URL: http://localhost:8080/api/tasks/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody TaskRequestDTO taskDTO) {
        return taskService.updateTask(id, taskDTO)
                .map(ResponseEntity::ok) // If update is successful, return 200 OK with the updated task
                .orElse(ResponseEntity.notFound().build()); // If task not found, return 404 Not Found
    }

    /**
     * API Endpoint to delete a task.
     * METHOD: DELETE
     * URL: http://localhost:8080/api/tasks/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        if (taskService.deleteTask(id)) {
            return ResponseEntity.noContent().build(); // Return 204 No Content on successful deletion
        } else {
            return ResponseEntity.notFound().build(); // Return 404 Not Found if the task doesn't exist
        }
    }
}