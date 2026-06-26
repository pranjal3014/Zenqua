package com.springboot.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.springboot.entity.Task;
import com.springboot.service.TaskService;

@RestController
@RequestMapping("/tasks")
public class TaskController {

	private final TaskService taskService;

	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}

	@PostMapping("/save")
	public ResponseEntity<Task> saveTask(@RequestBody Task task) {

		return new ResponseEntity<>(taskService.save(task), HttpStatus.CREATED);
	}

	@GetMapping("/findById/{id}")
	public ResponseEntity<Task> findById(@PathVariable Integer id) {

		return ResponseEntity.ok(taskService.findById(id));
	}

	@GetMapping("/all")
	public ResponseEntity<List<Task>> getAllTasks() {

		return ResponseEntity.ok(taskService.getAllTasks());
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<Task> updateTask(@PathVariable Integer id, @RequestBody Task task) {

		return ResponseEntity.ok(taskService.update(id, task));
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteTask(@PathVariable Integer id) {

		taskService.delete(id);

		return ResponseEntity.ok("Task Deleted Successfully");
	}
}