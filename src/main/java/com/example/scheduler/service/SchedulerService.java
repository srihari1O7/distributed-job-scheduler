package com.example.scheduler.service;

import com.example.scheduler.dto.JobRequest;
import com.example.scheduler.job.SimpleJob;
import lombok.RequiredArgsConstructor;
import org.quartz.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SchedulerService {

    private final Scheduler scheduler;

    public void scheduleJob(JobRequest jobRequest) {
        try {
            
            JobDetail jobDetail = JobBuilder.newJob(SimpleJob.class)
                    .withIdentity(jobRequest.getJobName(), jobRequest.getGroupName())
                    .build();

            
            Trigger trigger = TriggerBuilder.newTrigger()
                    .withIdentity(jobRequest.getJobName() + "_trigger", jobRequest.getGroupName())
                    .withSchedule(CronScheduleBuilder.cronSchedule(jobRequest.getCronExpression()))
                    .build();

            
            scheduler.scheduleJob(jobDetail, trigger);
            System.out.println("✅ Job Scheduled: " + jobRequest.getJobName());

        } catch (SchedulerException e) {
            e.printStackTrace();
        }
    }
}