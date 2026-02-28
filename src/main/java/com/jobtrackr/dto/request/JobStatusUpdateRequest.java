package com.jobtrackr.dto.request;

import com.jobtrackr.entity.JobStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for updating the status of a job application.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobStatusUpdateRequest {

    @NotNull(message = "Status is required")
    private JobStatus status;
}
