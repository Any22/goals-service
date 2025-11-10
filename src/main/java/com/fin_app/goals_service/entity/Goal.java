package com.fin_app.goals_service.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Goal {
    private String goalId;
    private String goalName;
    private double targetAmount;
    private double currentAmount;
    private LocalDateTime deadline;
    private String category;
    private MilestonesEntity milestones;

}
