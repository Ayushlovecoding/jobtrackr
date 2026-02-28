package com.jobtrackr.service;

import com.jobtrackr.dto.request.JobApplicationRequest;
import com.jobtrackr.dto.request.JobStatusUpdateRequest;
import com.jobtrackr.dto.response.JobApplicationResponse;
import com.jobtrackr.entity.JobApplication;
import com.jobtrackr.entity.User;
import com.jobtrackr.exception.ResourceNotFoundException;
import com.jobtrackr.exception.UnauthorizedAccessException;
import com.jobtrackr.repository.JobApplicationRepository;
import com.jobtrackr.repository.UserRepository;
import com.jobtrackr.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service handling job application CRUD operations.
 */
@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;
    private final UserRepository userRepository;

    /**
     * Create a new job application for the currently authenticated user.
     */
    @Transactional
    public JobApplicationResponse createJobApplication(JobApplicationRequest request) {
        User user = getCurrentUser();

        JobApplication jobApp = JobApplication.builder()
                .companyName(request.getCompanyName())
                .jobRole(request.getJobRole())
                .status(request.getStatus())
                .appliedDate(request.getAppliedDate())
                .user(user)
                .build();

        JobApplication saved = jobApplicationRepository.save(jobApp);
        return mapToResponse(saved);
    }

    /**
     * Get paginated job applications belonging to the authenticated user.
     */
    @Transactional(readOnly = true)
    public Page<JobApplicationResponse> getMyJobApplications(Pageable pageable) {
        Long userId = getCurrentUserDetails().getId();
        return jobApplicationRepository.findByUserId(userId, pageable)
                .map(this::mapToResponse);
    }

    /**
     * Update the status of a job application (only if owned by current user).
     */
    @Transactional
    public JobApplicationResponse updateJobApplicationStatus(Long id, JobStatusUpdateRequest request) {
        Long userId = getCurrentUserDetails().getId();

        JobApplication jobApp = jobApplicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job application not found with id: " + id));

        if (!jobApp.getUser().getId().equals(userId)) {
            throw new UnauthorizedAccessException("You can only update your own job applications");
        }

        jobApp.setStatus(request.getStatus());
        JobApplication updated = jobApplicationRepository.save(jobApp);
        return mapToResponse(updated);
    }

    /**
     * Delete a job application (only if owned by current user).
     */
    @Transactional
    public void deleteJobApplication(Long id) {
        Long userId = getCurrentUserDetails().getId();
        JobApplication jobApp = jobApplicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job application not found with id: " + id));
        if (!jobApp.getUser().getId().equals(userId)) {
            throw new UnauthorizedAccessException("You can only delete your own job applications");
        }
        jobApplicationRepository.delete(jobApp);
    }

    /**
     * Get all job applications (admin only) with pagination.
     */
    @Transactional(readOnly = true)
    public Page<JobApplicationResponse> getAllJobApplications(Pageable pageable) {
        return jobApplicationRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    // ---- Helper Methods ----

    /**
     * Get the currently authenticated User entity.
     */
    private User getCurrentUser() {
        CustomUserDetails userDetails = getCurrentUserDetails();
        return userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    /**
     * Get the CustomUserDetails from the SecurityContext.
     */
    private CustomUserDetails getCurrentUserDetails() {
        return (CustomUserDetails) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
    }

    /**
     * Map a JobApplication entity to its response DTO.
     */
    private JobApplicationResponse mapToResponse(JobApplication jobApp) {
        return JobApplicationResponse.builder()
                .id(jobApp.getId())
                .companyName(jobApp.getCompanyName())
                .jobRole(jobApp.getJobRole())
                .status(jobApp.getStatus())
                .appliedDate(jobApp.getAppliedDate())
                .userId(jobApp.getUser().getId())
                .userName(jobApp.getUser().getName())
                .build();
    }
}
