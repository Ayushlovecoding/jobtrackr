package com.jobtrackr.dto.response;

import com.jobtrackr.entity.JobStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO for job application response.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobApplicationResponse {

    private Long id;
    private String companyName;
    private String jobRole;
    private JobStatus status;
    private LocalDate appliedDate;
    private Long userId;
    private String userName;
}
