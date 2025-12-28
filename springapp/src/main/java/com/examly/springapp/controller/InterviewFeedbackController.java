package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.service.InterviewFeedbackService;

@RestController
@RequestMapping("/api/interview-feedbacks")
public class InterviewFeedbackController {

    @Autowired
    private InterviewFeedbackService interviewFeedbackService;

    @PostMapping
    public ResponseEntity<InterviewFeedback> addFeedback(
            @RequestBody InterviewFeedback feedback) {
        return new ResponseEntity<>(
                interviewFeedbackService.addFeedback(feedback),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<InterviewFeedback>> getAllFeedbacks() {
        return ResponseEntity.ok(
                interviewFeedbackService.getAllFeedbacks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InterviewFeedback> getFeedbackById(
            @PathVariable int id) {
        return ResponseEntity.ok(
                interviewFeedbackService.getFeedbackById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InterviewFeedback> updateFeedback(
            @PathVariable int id,
            @RequestBody InterviewFeedback feedback) {
        return ResponseEntity.ok(
                interviewFeedbackService.updateFeedback(id, feedback));
    }

    @GetMapping("/application/{applicationId}")
    public ResponseEntity<List<InterviewFeedback>> getFeedbacksByJobApplication(
            @PathVariable int applicationId) {
        return ResponseEntity.ok(
                interviewFeedbackService.getFeedbacksByJobApplication(applicationId));
    }
}
