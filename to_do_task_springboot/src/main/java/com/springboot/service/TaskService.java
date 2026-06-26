package com.springboot.service;

import java.util.List;

import com.springboot.dto.AssignTaskRequest;
import com.springboot.dto.UpdateStatusRequest;
import com.springboot.entity.Task;

public interface TaskService {

	Task assignTask(AssignTaskRequest request);

	List<Task> getAllTasks();

	List<Task> getTasksByUser(Integer userId);

	Task updateTaskStatus(Integer taskId, UpdateStatusRequest request);

	Task findById(Integer id);

	Task save(Task task);

	Task update(Integer id, Task task);

	void delete(Integer id);
}