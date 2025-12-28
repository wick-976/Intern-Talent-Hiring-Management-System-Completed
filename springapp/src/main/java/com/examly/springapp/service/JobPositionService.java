package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.JobPosition;

public interface JobPositionService {

    JobPosition addJobPosition(JobPosition jobPosition);

    List<JobPosition> getAllJobPositions();

    JobPosition getJobPositionById(int id);

    JobPosition updateJobPosition(int id, JobPosition jobPosition);

    // ✅ Day 11 – SEARCH
    List<JobPosition> searchJobPositions(String keyword);
}
