package com.planner.api.service;

import com.planner.api.dto.TaskRequestDTO;
import com.planner.api.model.Task;
import com.planner.api.model.User;
import com.planner.api.repository.TaskRepository;
import com.planner.api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository; // Injected to find users

    /**
     * Retrieves all tasks from the database.
     * @return a list of all Task entities.
     */
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    /**
     * Creates a new task based on the DTO and assigns it to a user.
     * @param taskDTO The DTO containing task details and the assigned user's ID.
     * @return The saved Task entity.
     */
    @Transactional
    public Task createTask(TaskRequestDTO taskDTO) {
        Task task = new Task();
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setStatus(taskDTO.getStatus());
        task.setDeadline(taskDTO.getDeadline());
        task.setDepartment(taskDTO.getDepartment());

        // Find the user by the ID from the DTO and assign the task
        if (taskDTO.getAssignedToId() != null) {
            User assignedUser = userRepository.findById(taskDTO.getAssignedToId())
                    .orElseThrow(() -> new RuntimeException("Error: User not found with id: " + taskDTO.getAssignedToId()));
            task.setAssignedTo(assignedUser);
        }

        return taskRepository.save(task);
    }

    /**
     * Updates an existing task with new details from the DTO.
     * @param id The ID of the task to update.
     * @param taskDTO The DTO containing the new task details.
     * @return An Optional containing the updated Task entity, or empty if not found.
     */
    @Transactional
    public Optional<Task> updateTask(Long id, TaskRequestDTO taskDTO) {
        // Find the existing task by its ID
        return taskRepository.findById(id).map(existingTask -> {
            // Update all fields from the DTO
            existingTask.setTitle(taskDTO.getTitle());
            existingTask.setDescription(taskDTO.getDescription());
            existingTask.setStatus(taskDTO.getStatus());
            existingTask.setDeadline(taskDTO.getDeadline());
            existingTask.setDepartment(taskDTO.getDepartment());

            // Find and update the assigned user
            if (taskDTO.getAssignedToId() != null) {
                User assignedUser = userRepository.findById(taskDTO.getAssignedToId())
                        .orElseThrow(() -> new RuntimeException("Error: User not found with id: " + taskDTO.getAssignedToId()));
                existingTask.setAssignedTo(assignedUser);
            } else {
                existingTask.setAssignedTo(null); // Allows for un-assigning a task
            }

            // Save the updated task back to the database
            return taskRepository.save(existingTask);
        });
    }

    /**
     * Deletes a task by its ID.
     * @param id The ID of the task to delete.
     * @return true if the task was found and deleted, false otherwise.
     */
    public boolean deleteTask(Long id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
            return true;
        }
        return false;
    }
}