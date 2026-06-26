package com.springboot.exception;

public class TaskNotFoundException extends RuntimeException{

	public TaskNotFoundException(String msg) {
		super(msg);
	}
	
}
