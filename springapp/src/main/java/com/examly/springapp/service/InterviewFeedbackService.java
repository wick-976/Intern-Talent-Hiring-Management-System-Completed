package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.InterviewFeedback;

public interface InterviewFeedbackService {

    InterviewFeedback addFeedback(InterviewFeedback feedback);

    List<InterviewFeedback> getAllFeedbacks();

    InterviewFeedback getFeedbackById(int id);

    InterviewFeedback updateFeedback(int id, InterviewFeedback feedback);

    List<InterviewFeedback> getFeedbacksByJobApplication(int applicationId);
}
