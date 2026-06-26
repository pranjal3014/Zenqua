package com.springboot.dto;
import lombok.Data;

@Data
public class AssignTaskRequest {

    private String title;
    private String disc;
    private Integer userId;
}