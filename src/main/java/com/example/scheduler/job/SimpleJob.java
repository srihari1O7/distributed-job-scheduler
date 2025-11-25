package com.example.scheduler.job;

import com.example.scheduler.entity.JobHistory;
import com.example.scheduler.repository.JobHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class SimpleJob implements Job {

    private final JobHistoryRepository historyRepository;

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        // 1. Do the work (e.g., Send Email)
        System.out.println("⚡ JOB RUNNING: Saving to Database...");

        // 2. Save the history to MySQL
        JobHistory history = new JobHistory();
        history.setJobName(context.getJobDetail().getKey().getName());
        history.setStatus("SUCCESS");
        history.setExecutionTime(LocalDateTime.now());

        historyRepository.save(history);
    }
}