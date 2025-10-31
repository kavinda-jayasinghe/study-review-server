package lk.StudyReview.study_review.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class UserSuggestionDto {
    private Long   id;
    private String fullName;   // "First Last"
    private String role;       // TEACHER / STUDENT
}