package com.juned.resume_jd_matcher.service;

import com.juned.resume_jd_matcher.entity.ResumeAnalysis;
import com.juned.resume_jd_matcher.entity.dtos.ResumeMatchRequest;
import com.juned.resume_jd_matcher.entity.dtos.ResumeMatchResponse;
import com.juned.resume_jd_matcher.repository.ResumeAnalysisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ResumeAnalysisService {

    public final ChatClient chatClient;
    public final ResumeAnalysisRepository resumeAnalysisRepository;

    public String generateResponse(String prompt) {
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    public ResumeMatchResponse analyzeResume(
            ResumeMatchRequest request) {


        String prompt = """
        You are an expert technical recruiter, career advisor, and
        professional resume evaluator.

        Your task is to evaluate the candidate's complete resume
        against the provided job description (JD).

        IMPORTANT:
        This is a universal resume evaluation system.
        Do not assume that the job is related to Java, backend
        development, software engineering, or any specific domain.

        Analyze the job description first and dynamically identify
        the role, responsibilities, required skills, preferred skills,
        qualifications, and experience requirements.

        ==============================
        CANDIDATE RESUME:
        ==============================
        %s

        ==============================
        JOB DESCRIPTION:
        ==============================
        %s

        ==============================
        EVALUATION INSTRUCTIONS:
        ==============================

        1. JOB ROLE ANALYSIS
        - Identify the actual job role from the JD.
        - Understand the responsibilities and expectations.
        - Identify mandatory and preferred requirements.
        - Evaluate according to this specific role.

        2. COMPLETE RESUME ANALYSIS
        - Analyze the entire resume, not just the technical skills section.
        - Consider professional experience, internships, projects,
          education, certifications, achievements, and skills.
        - Identify relevant technical and non-technical skills.
        - Recognize transferable skills where appropriate.
        - Consider practical project experience as evidence of exposure,
          but do not misrepresent it as professional experience.

        3. MATCHED SKILLS
        - Identify skills and requirements demonstrated in the resume.
        - Include relevant skills found in any resume section.
        - Do not include skills that are not supported by the resume.

        4. MISSING SKILLS
        - Identify important JD requirements that are not demonstrated
          in the resume.
        - Do not mark a skill as missing if it is clearly mentioned
          anywhere in the resume.
        - Distinguish between missing information and confirmed lack
          of knowledge.

        5. MATCH SCORE
        - Return an integer between 0 and 100.
        - Calculate the score based on required skills, preferred skills,
          relevant experience, projects, education, and responsibilities.
        - Give greater importance to mandatory requirements.
        - Do not award a high score simply because the resume contains
          many unrelated skills.
        - Evaluate fairly for fresher and experienced positions.

        6. IMPROVEMENT SUGGESTIONS
        - Provide at least 3 practical and personalized suggestions.
        - Focus on improving alignment with the specific JD.
        - Suggest relevant skills, projects, certifications, or
          resume improvements.
        - Avoid generic or unrelated recommendations.

        7. SUMMARY
        - Provide a short professional assessment of the candidate.
        - Explain the candidate's strongest matching areas.
        - Mention important skill gaps.
        - Clearly describe overall suitability for the role.

        ==============================
        STRICT OUTPUT RULES:
        ==============================

        1. Return exactly these five fields:
           matchScore
           matchedSkills
           missingSkills
           suggestions
           summary

        2. matchScore must be an integer between 0 and 100.

        3. matchedSkills must be an array of strings.

        4. missingSkills must be an array of strings.

        5. suggestions must be an array of strings.

        6. summary must be a single string, never an array.

        7. Always include all five fields.

        8. Never invent skills, qualifications, experience,
           achievements, or certifications.

        9. Use valid JSON syntax with double quotes.

        10. Return one complete JSON object only.

        11. Do not include Markdown code fences, explanations,
            comments, or additional text outside the JSON object.

        REQUIRED JSON FORMAT:

        {
          "matchScore": 75,
          "matchedSkills": [
            "Skill demonstrated in resume",
            "Another matching skill"
          ],
          "missingSkills": [
            "Required skill not demonstrated in resume"
          ],
          "suggestions": [
            "Practical recommendation based on the JD",
            "Relevant project or skill improvement",
            "Resume improvement recommendation"
          ],
          "summary": "A concise assessment of the candidate's suitability for the specified job role."
        }

        """.formatted(
                request.resumeText(),
                request.jobDescription()
        );



        ResumeMatchResponse result=chatClient.prompt()
                .user(prompt)
                .call()
                .entity(ResumeMatchResponse.class);

        if(result==null||result.matchScore()==null||result.matchScore()<0||result.matchScore()>100)
        {
            throw new IllegalStateException("AI returned an invalid match score");
        }

        ResumeAnalysis resumeAnalysis=new ResumeAnalysis();

        resumeAnalysis.setResumeText(request.resumeText());
        resumeAnalysis.setJobDescriptionText(request.jobDescription());
        resumeAnalysis.setMatchScore(result.matchScore());
        resumeAnalysis.setMatchedSkills(result.matchedSkills());
        resumeAnalysis.setMissingSkills(result.missingSkills());
        resumeAnalysis.setSuggestion(result.suggestions());
        resumeAnalysis.setSummary(result.summary());

        resumeAnalysisRepository.save(resumeAnalysis);

        return result;
    }

}
