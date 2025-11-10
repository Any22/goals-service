package com.fin_app.goals_service.dto;

import com.fin_app.goals_service.entity.Goal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class SavingGoalDTO {
    private String id;
    private String userId;
    private Map<String, Goal> goals = new HashMap<>();
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
