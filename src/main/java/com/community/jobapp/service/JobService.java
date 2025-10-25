package com.community.jobapp.service;

import com.community.jobapp.dto.JobRequest;
import com.community.jobapp.exception.ResourceNotFoundException;
import com.community.jobapp.model.Job;
import com.community.jobapp.repository.JobRepository;
import com.community.jobapp.util.JobMapper;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job createJob(JobRequest request) {
        Job job = JobMapper.fromRequest(request);
        return jobRepository.save(job);
    }

    public List<Job> listJobs() {
        return jobRepository.findAll();
    }

    public Job getJob(String jobId) {
        return jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found: " + jobId));
    }

    public Job updateStatus(String jobId, Job.JobStatus status) {
        Job job = getJob(jobId);
        job.setStatus(status);
        return jobRepository.save(job);
    }

    public List<Job> listByCity(String city) {
        return jobRepository.findByCityIgnoreCase(city);
    }
}
