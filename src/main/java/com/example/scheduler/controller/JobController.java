package com.example.scheduler.controller;

import com.example.scheduler.dto.JobRequest;
import com.example.scheduler.service.SchedulerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

    private final SchedulerService schedulerService;

    @PostMapping("/schedule")
    public String scheduleJob(@RequestBody JobRequest jobRequest) {
        schedulerService.scheduleJob(jobRequest);
        return "Job scheduled successfully!";
    }
}