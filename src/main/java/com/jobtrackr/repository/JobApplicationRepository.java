package com.jobtrackr.repository;

import com.jobtrackr.entity.JobApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for JobApplication entity operations.
 */
@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    /**
     * Find all job applications belonging to a specific user (paginated).
     */
    Page<JobApplication> findByUserId(Long userId, Pageable pageable);
}
