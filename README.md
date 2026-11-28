# AI-Powered Resume & JD Matcher

An AI-powered backend application that analyzes a candidate's resume against a job description using a locally hosted Large Language Model (LLM) through Spring AI and Ollama.

The application evaluates candidate profiles, generates an estimated job match score, identifies matching and missing skills, and provides personalized suggestions to improve resume relevance.

## Key Features

- **AI-Based Resume Analysis:** Compare resumes with job descriptions using Llama 3.2.
- **Match Score:** Generate an estimated compatibility score between 0 and 100.
- **Skill Gap Analysis:** Identify matching skills and skills not demonstrated in the resume.
- **Improvement Suggestions:** Provide practical, personalized recommendations.
- **Analysis History:** Store resume analysis results in PostgreSQL.
- **RESTful APIs:** Expose endpoints for resume analysis and retrieving previous results.
- **Local AI Integration:** Run the LLM locally using Ollama without requiring a cloud AI API.

## Technology Stack

- Java 21
- Spring Boot
- Spring AI
- Ollama – Llama 3.2
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven
- Postman
- Swagger / OpenAPI

## Project Objective

To demonstrate practical AI integration in Java backend development by building a RESTful application that automates resume evaluation and helps candidates understand how their profiles align with different job opportunities.