package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.JobPosition;

@Repository
public interface JobPositionRepository extends JpaRepository<JobPosition, Integer> {

    // ✅ Day 11 – SEARCH QUERY (MUST be inside interface)
    List<JobPosition> findByPositionTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String title, String description);
}
