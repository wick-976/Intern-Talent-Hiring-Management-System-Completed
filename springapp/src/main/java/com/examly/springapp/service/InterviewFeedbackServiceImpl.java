package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.repository.InterviewFeedbackRepository;

@Service
public class InterviewFeedbackServiceImpl implements InterviewFeedbackService {

    @Autowired
    private InterviewFeedbackRepository interviewFeedbackRepository;

    @Override
    public InterviewFeedback addFeedback(InterviewFeedback feedback) {
        return interviewFeedbackRepository.save(feedback);
    }

    @Override
    public List<InterviewFeedback> getAllFeedbacks() {
        return interviewFeedbackRepository.findAll();
    }

    @Override
    public InterviewFeedback getFeedbackById(int id) {
        return interviewFeedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview feedback not found"));
    }

    @Override
    public InterviewFeedback updateFeedback(int id, InterviewFeedback feedback) {
        InterviewFeedback existing = interviewFeedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview feedback not found"));

        existing.setContent(feedback.getContent());
        existing.setIsInternal(feedback.getIsInternal());
        existing.setInterviewRound(feedback.getInterviewRound());

        return interviewFeedbackRepository.save(existing);
    }

    @Override
    public List<InterviewFeedback> getFeedbacksByJobApplication(int applicationId) {
        return interviewFeedbackRepository
                .findByJobApplicationApplicationId(applicationId);
    }
}
