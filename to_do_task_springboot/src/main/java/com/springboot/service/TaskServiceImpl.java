package com.springboot.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.springboot.dto.AssignTaskRequest;
import com.springboot.dto.UpdateStatusRequest;
import com.springboot.entity.Task;
import com.springboot.entity.User;
import com.springboot.exception.ResourceNotFoundException;
import com.springboot.repository.TaskRepository;
import com.springboot.repository.UserRepository;

@Service
public class TaskServiceImpl implements TaskService {

	private final TaskRepository taskRepository;
	private final UserRepository userRepository;

	public TaskServiceImpl(TaskRepository taskRepository, UserRepository userRepository) {

		this.taskRepository = taskRepository;
		this.userRepository = userRepository;
	}

	@Override
	public Task assignTask(AssignTaskRequest request) {

		User user = userRepository.findById(request.getUserId())
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id : " + request.getUserId()));

		Task task = Task.builder().title(request.getTitle()).disc(request.getDisc()).status("PENDING")
				.assignedUser(user).build();

		return taskRepository.save(task);
	}

	@Override
	public List<Task> getAllTasks() {

		return taskRepository.findAll();
	}

	@Override
	public List<Task> getTasksByUser(Integer userId) {

		return taskRepository.findByAssignedUserUid(userId);
	}

	@Override
	public Task updateTaskStatus(Integer taskId, UpdateStatusRequest request) {

		Task task = taskRepository.findById(taskId)
				.orElseThrow(() -> new ResourceNotFoundException("Task not found with id : " + taskId));

		task.setStatus(request.getStatus());

		return taskRepository.save(task);
	}

	@Override
	public Task findById(Integer id) {

		return taskRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Task not found with id : " + id));
	}

	@Override
	public Task save(Task task) {

		return taskRepository.save(task);
	}

	@Override
	public Task update(Integer id, Task task) {

		Task existingTask = taskRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Task not found with id : " + id));

		existingTask.setTitle(task.getTitle());
		System.out.println(existingTask.getDisc());
		existingTask.setDisc(task.getDisc());
		existingTask.setStatus(task.getStatus());

		return taskRepository.save(existingTask);
	}

	@Override
	public void delete(Integer id) {

		Task task = taskRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Task not found with id : " + id));

		taskRepository.delete(task);
	}
}