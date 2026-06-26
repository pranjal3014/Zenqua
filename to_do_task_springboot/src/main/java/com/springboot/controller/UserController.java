package com.springboot.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.springboot.dto.UpdateStatusRequest;
import com.springboot.entity.Task;
import com.springboot.service.TaskService;

@RestController
@RequestMapping("/user")
public class UserController {

	private final TaskService taskService;

	public UserController(TaskService taskService) {
		this.taskService = taskService;
	}

	@GetMapping("/tasks/{userId}")
	public ResponseEntity<List<Task>> getUserTasks(@PathVariable Integer userId) {

		return ResponseEntity.ok(taskService.getTasksByUser(userId));
	}

	@PutMapping("/tasks/{taskId}/status")
	public ResponseEntity<Task> updateStatus(@PathVariable Integer taskId, @RequestBody UpdateStatusRequest request) {

		return ResponseEntity.ok(taskService.updateTaskStatus(taskId, request));
	}
}