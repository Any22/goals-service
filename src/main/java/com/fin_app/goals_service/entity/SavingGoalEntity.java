package com.fin_app.goals_service.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Document(collection="goals")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SavingGoalEntity {
    @Id
    private String id;
    private String userId;
    private Map<String,Goal> goals = new HashMap<>();

    @CreatedDate
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
//https://www.youtube.com/watch?v=_FdKTSFnWeg&t=5392s



