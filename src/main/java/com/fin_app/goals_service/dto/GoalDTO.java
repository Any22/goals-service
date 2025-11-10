package com.fin_app.goals_service.dto;

import com.fin_app.goals_service.entity.MilestonesEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoalDTO {
    private String goalId;
    private String goalName;
    private double targetAmount;
    private double currentAmount;
    private LocalDateTime deadline;
    private String category;
    private MilestonesEntity milestones;
}
