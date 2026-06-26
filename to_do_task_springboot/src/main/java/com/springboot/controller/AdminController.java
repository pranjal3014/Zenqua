package com.springboot.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.springboot.dto.AssignTaskRequest;
import com.springboot.entity.Task;
import com.springboot.entity.User;
import com.springboot.service.TaskService;
import com.springboot.service.UserService;

@RestController
@RequestMapping("/admin")
public class AdminController {

	private final UserService userService;
	private final TaskService taskService;

	public AdminController(UserService userService, TaskService taskService) {

		this.userService = userService;
		this.taskService = taskService;
	}

	@GetMapping("/users")
	public ResponseEntity<List<User>> getAllUsers() {

		return ResponseEntity.ok(userService.getAllUsers());
	}

	@GetMapping("/tasks")
	public ResponseEntity<List<Task>> getAllTasks() {

		return ResponseEntity.ok(taskService.getAllTasks());
	}

	@PostMapping("/assign")
	public ResponseEntity<Task> assignTask(@RequestBody AssignTaskRequest request) {

		Task task = taskService.assignTask(request);

		return new ResponseEntity<>(task, HttpStatus.CREATED);
	}
}