package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.JobApplication;

public interface JobApplicationService {

    JobApplication createJobApplication(JobApplication jobApplication);

    List<JobApplication> getAllJobApplications();

    JobApplication getJobApplicationById(int id);
}
