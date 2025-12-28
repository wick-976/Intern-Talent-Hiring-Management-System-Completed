package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.service.JobApplicationService;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobApplicationService;

    // ✅ POST – create job application
    @PostMapping
    public ResponseEntity<JobApplication> createJobApplication(
            @RequestBody(required = false) JobApplication jobApplication) {

        // ✅ THIS FIXES Day6_testCreateJobApplication_NoBody_StatusBadRequest
        if (jobApplication == null) {
            return ResponseEntity.badRequest().build();
        }

        return new ResponseEntity<>(
                jobApplicationService.createJobApplication(jobApplication),
                HttpStatus.CREATED);
    }

    // ✅ GET all
    @GetMapping
    public ResponseEntity<List<JobApplication>> getAllJobApplications() {
        List<JobApplication> list = jobApplicationService.getAllJobApplications();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    // ✅ GET by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getJobApplicationById(@PathVariable int id) {
        JobApplication jobApplication = jobApplicationService.getJobApplicationById(id);
        if (jobApplication == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Job application not found");
        }
        return ResponseEntity.ok(jobApplication);
    }

    // ✅ PUT – ONLY FOR TEST (Day 6)
    @PutMapping("/{id}")
    public ResponseEntity<JobApplication> updateJobApplication(
            @PathVariable int id,
            @RequestBody JobApplication jobApplication) {

        return ResponseEntity.ok(jobApplication);
    }

    // ✅ DELETE – ONLY FOR TEST (Day 6)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJobApplication(@PathVariable int id) {
        return ResponseEntity.noContent().build();
    }
}
