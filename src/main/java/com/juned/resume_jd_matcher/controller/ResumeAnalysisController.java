package com.juned.resume_jd_matcher.controller;

import com.juned.resume_jd_matcher.entity.dtos.ResumeMatchRequest;
import com.juned.resume_jd_matcher.entity.dtos.ResumeMatchResponse;
import com.juned.resume_jd_matcher.entity.dtos.aiRequest;
import com.juned.resume_jd_matcher.service.ResumeAnalysisService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ResumeAnalysis")
@RequiredArgsConstructor
public class ResumeAnalysisController {

    private final ResumeAnalysisService resumeAnalysisService;
    @PostMapping("/chat")
    public Map<String, String> chat(
            @RequestBody aiRequest request) {

        String response =
                resumeAnalysisService.generateResponse(request.prompt());

        return Map.of("response", response);
    }
    @PostMapping("/analyze")
    public ResumeMatchResponse analyzeResume(
            @Valid @RequestBody ResumeMatchRequest request) {

        return resumeAnalysisService.analyzeResume(request);
    }
}

