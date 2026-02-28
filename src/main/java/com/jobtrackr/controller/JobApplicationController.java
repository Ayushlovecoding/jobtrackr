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

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
@Tag(name = "Job Applications", description = "Create and manage your job applications")
@SecurityRequirement(name = "bearerAuth")
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @PostMapping
    @Operation(summary = "Add a new job application")
    public ResponseEntity<JobApplicationResponse> create(@Valid @RequestBody JobApplicationRequest request) {
        return new ResponseEntity<>(jobApplicationService.createJobApplication(request), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all my job applications")
    public ResponseEntity<Page<JobApplicationResponse>> getAll(
            @PageableDefault(size = 20) Pageable pageable) {
        return ResponseEntity.ok(jobApplicationService.getMyJobApplications(pageable));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Update the status of a job application")
    public ResponseEntity<JobApplicationResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody JobStatusUpdateRequest request) {
        return ResponseEntity.ok(jobApplicationService.updateJobApplicationStatus(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a job application")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        jobApplicationService.deleteJobApplication(id);
        return ResponseEntity.noContent().build();
    }
}
