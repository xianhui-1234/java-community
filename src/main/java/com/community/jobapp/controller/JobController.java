package com.community.jobapp.controller;

import com.community.jobapp.dto.ApiResponse;
import com.community.jobapp.dto.JobRequest;
import com.community.jobapp.model.Job;
import com.community.jobapp.service.JobService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Job>> createJob(@Valid @RequestBody JobRequest request) {
        Job job = jobService.createJob(request);
        return ResponseEntity.ok(ApiResponse.ok("created", job));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Job>>> listJobs(@RequestParam(required = false) String city) {
        if (city != null && !city.isBlank()) {
            return ResponseEntity.ok(ApiResponse.ok(jobService.listByCity(city)));
        }
        return ResponseEntity.ok(ApiResponse.ok(jobService.listJobs()));
    }

    @GetMapping("/{jobId}")
    public ResponseEntity<ApiResponse<Job>> getJob(@PathVariable String jobId) {
        return ResponseEntity.ok(ApiResponse.ok(jobService.getJob(jobId)));
    }

    @PostMapping("/{jobId}/status")
    public ResponseEntity<ApiResponse<Job>> updateStatus(@PathVariable String jobId,
                                                         @RequestParam Job.JobStatus status) {
        return ResponseEntity.ok(ApiResponse.ok(jobService.updateStatus(jobId, status)));
    }
}
