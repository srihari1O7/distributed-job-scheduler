package com.example.scheduler.dto;

import lombok.Data;

@Data
public class JobRequest {
    private String jobName;
    private String groupName;
    private String cronExpression; 
}