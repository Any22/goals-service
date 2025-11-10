package com.fin_app.goals_service.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDateTime;
@Data
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SavingGoalRequest {
    private String userId;
    private String goalName;
    private Double targetAmount;
    private Double currentAmount;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime deadline;
    private String category;
    private Milestones milestones;

}
