package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.service.JobPositionService;

@RestController
@RequestMapping("/api/job-positions")
public class JobPositionController {

    @Autowired
    private JobPositionService jobPositionService;

    @PostMapping
    public ResponseEntity<JobPosition> addJobPosition(
            @RequestBody JobPosition jobPosition) {
        return new ResponseEntity<>(
                jobPositionService.addJobPosition(jobPosition),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<JobPosition>> getAllJobPositions() {
        return ResponseEntity.ok(
                jobPositionService.getAllJobPositions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPosition> getJobPositionById(
            @PathVariable int id) {
        return ResponseEntity.ok(
                jobPositionService.getJobPositionById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobPosition> updateJobPosition(
            @PathVariable int id,
            @RequestBody JobPosition jobPosition) {
        return ResponseEntity.ok(
                jobPositionService.updateJobPosition(id, jobPosition));
    }

    @GetMapping("/search/{keyword}")
         public ResponseEntity<List<JobPosition>> searchJobPositions(
        @PathVariable String keyword) {
    return ResponseEntity.ok(
            jobPositionService.searchJobPositions(keyword));
}

}
