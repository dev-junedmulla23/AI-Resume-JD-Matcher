package com.juned.resume_jd_matcher.entity.dtos;

import java.util.List;

public record ResumeMatchResponse(Integer matchScore,
                                  List<String> matchedSkills,
                                  List<String> missingSkills,
                                  List<String> suggestions,
                                  String summary) {
}
