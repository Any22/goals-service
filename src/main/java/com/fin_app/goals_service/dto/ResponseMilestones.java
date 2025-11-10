package com.fin_app.goals_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResponseMilestones {
    private String milestoneName;
    private Double amount;
    private boolean status;

}
