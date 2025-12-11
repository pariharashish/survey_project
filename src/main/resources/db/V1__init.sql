 CREATE TABLE IF NOT EXISTS survey_type (
  survey_type_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  survey_type_name VARCHAR(120) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS survey (
  survey_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  survey_name VARCHAR(200) NOT NULL,
  survey_type_id BIGINT NOT NULL,
  active_survey BOOLEAN NOT NULL,
  CONSTRAINT fk_survey_survey_type
    FOREIGN KEY (survey_type_id) REFERENCES survey_type(survey_type_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS survey_questions (
  survey_question_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  questions VARCHAR(1000) NOT NULL,
  survey_id BIGINT NOT NULL,
  CONSTRAINT fk_questions_survey
    FOREIGN KEY (survey_id) REFERENCES survey(survey_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS survey_responses (
  survey_response_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  response_data JSON NOT NULL,
  survey_id BIGINT NOT NULL,
  survey_question_id BIGINT NOT NULL,
  CONSTRAINT fk_responses_survey
    FOREIGN KEY (survey_id) REFERENCES survey(survey_id),
  CONSTRAINT fk_responses_question
    FOREIGN KEY (survey_question_id) REFERENCES survey_questions(survey_question_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
