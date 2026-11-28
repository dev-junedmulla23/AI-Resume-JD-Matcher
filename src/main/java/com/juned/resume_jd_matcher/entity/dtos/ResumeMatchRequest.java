package com.juned.resume_jd_matcher.entity.dtos;

import jakarta.validation.constraints.NotBlank;

public record ResumeMatchRequest(@NotBlank(message = "Resume text is required")
                                  String resumeText,
                                 @NotBlank(message = "Job description is required")
                                  String jobDescription) {
}
