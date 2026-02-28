package com.jobtrackr.controller;

import com.jobtrackr.dto.response.JobApplicationResponse;
import com.jobtrackr.dto.response.UserResponse;
import com.jobtrackr.service.JobApplicationService;
import com.jobtrackr.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for admin-only operations.
 */
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Admin", description = "Admin-only endpoints")
public class AdminController {

    private final UserService userService;
    private final JobApplicationService jobApplicationService;

    /**
     * Get all registered users.
     */
    @GetMapping("/users")
    @Operation(summary = "Get all registered users (Admin only)")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    /**
     * Get all job applications with pagination.
     */
    @GetMapping("/jobs")
    @Operation(summary = "Get all job applications (Admin only, paginated)")
    public ResponseEntity<Page<JobApplicationResponse>> getAllJobApplications(
            @PageableDefault(size = 10, sort = "appliedDate") Pageable pageable) {
        Page<JobApplicationResponse> jobs = jobApplicationService.getAllJobApplications(pageable);
        return ResponseEntity.ok(jobs);
    }
}
