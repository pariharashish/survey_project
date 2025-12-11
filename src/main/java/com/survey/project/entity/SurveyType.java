package com.survey.project.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "survey_type")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SurveyType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "survey_type_id")
    private Long surveyTypeId;

    @Column(name = "survey_type_name", nullable = false, length = 120)
    private String surveyTypeName;
}
