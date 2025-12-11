package com.survey.project.controller;


import com.survey.project.dto.SurveyResponseDto;
import com.survey.project.dto.SurveyResponseRequest;
import com.survey.project.service.SurveyResponseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/survey-responses")
@RequiredArgsConstructor
public class SurveyResponseController {

    private final SurveyResponseService surveyResponseService;

    // POST /api/survey-responses
    // Body: { surveyId, surveyQuestionId, responseData: {...} }
    @PostMapping
    public ResponseEntity<SurveyResponseDto> saveResponse(@Valid @RequestBody SurveyResponseRequest req) {
        SurveyResponseDto saved = surveyResponseService.saveResponse(req);
        return ResponseEntity.ok(saved);
    }

    // GET /api/survey-responses
    @GetMapping
    public ResponseEntity<List<SurveyResponseDto>> getAllResponses() {
        List<SurveyResponseDto> all = surveyResponseService.getAllResponses();
        return ResponseEntity.ok(all);
    }

    // GET /api/survey-responses/by-survey/{surveyId}
    @GetMapping("/by-survey/{surveyId}")
    public ResponseEntity<List<SurveyResponseDto>> getResponsesBySurvey(@PathVariable Long surveyId) {
        List<SurveyResponseDto> list = surveyResponseService.getResponsesBySurveyId(surveyId);
        return ResponseEntity.ok(list);
    }
}

