package com.fin_app.goals_service.entity;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MilestonesEntity {
    private String milestoneName;
    private double amount;
    private boolean status;

}
