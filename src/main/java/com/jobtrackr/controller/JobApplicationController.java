package com.jobtrackr.controller;

import com.jobtrackr.dto.request.JobApplicationRequest;
import com.jobtrackr.dto.request.JobStatusUpdateRequest;
import com.jobtrackr.dto.response.JobApplicationResponse;
import com.jobtrackr.service.JobApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for user-level job application operations.
 */
@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Job Applications", description = "CRUD operations for job applications")
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    /**
     * Add a new job application.
     */
    @PostMapping
    @Operation(summary = "Add a new job application")
    public ResponseEntity<JobApplicationResponse> addJobApplication(
            @Valid @RequestBody JobApplicationRequest request) {
        JobApplicationResponse response = jobApplicationService.createJobApplication(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Get own job applications with pagination.
     */
    @GetMapping
    @Operation(summary = "Get your own job applications (paginated)")
    public ResponseEntity<Page<JobApplicationResponse>> getMyJobApplications(
            @PageableDefault(size = 10, sort = "appliedDate") Pageable pageable) {
        Page<JobApplicationResponse> response = jobApplicationService.getMyJobApplications(pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * Update the status of own job application.
     */
    @PutMapping("/{id}")
    @Operation(summary = "Update status of your own job application")
    public ResponseEntity<JobApplicationResponse> updateJobApplicationStatus(
            @PathVariable Long id,
            @Valid @RequestBody JobStatusUpdateRequest request) {
        JobApplicationResponse response = jobApplicationService.updateJobApplicationStatus(id, request);
        return ResponseEntity.ok(response);
    }
}
