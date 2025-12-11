package com.survey.project.controller;


import com.survey.project.dto.CreateSurveyRequest;
import com.survey.project.entity.Survey;
import com.survey.project.service.SurveyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/surveys")
@RequiredArgsConstructor
public class SurveyController {

    private final SurveyService surveyService;

    // POST /api/surveys
    // Body: { surveyName, surveyTypeId, activeSurvey, questions: ["q1","q2"] }
    @PostMapping
    public ResponseEntity<Survey> createSurvey(@Valid @RequestBody CreateSurveyRequest req) {
        Survey created = surveyService.createSurvey(req);
        return ResponseEntity.ok(created);
    }
}
