package com.fin_app.goals_service.mapper;

import com.fin_app.goals_service.dto.ResponseMilestones;
import com.fin_app.goals_service.dto.SavingGoalRequest;
import com.fin_app.goals_service.dto.SavingGoalDTO;
import com.fin_app.goals_service.entity.Goal;
import com.fin_app.goals_service.entity.MilestonesEntity;
import com.fin_app.goals_service.entity.SavingGoalEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;


@Slf4j
@RequiredArgsConstructor
@Component
public class MapperClass {
    public SavingGoalDTO mapToResponse(SavingGoalEntity savedGoals) {
        return SavingGoalDTO
                .builder()
                .userId(savedGoals.getUserId())
                .goalId(savedGoals.getGoalId())
                .goalName(savedGoals.getGoalName())
                .targetAmount(savedGoals.getTargetAmount())
                .currentAmount(savedGoals.getCurrentAmount())
                .deadline(savedGoals.getDeadline())
                .category(savedGoals.getCategory())
                .milestones(this.getResponseMilestones(savedGoals))
                .build();
    }

    private ResponseMilestones getResponseMilestones(SavingGoalEntity savedGoals) {
        return ResponseMilestones.builder()
                .milestoneName(savedGoals.getMilestones().getMilestoneName())
                .amount(savedGoals.getMilestones().getAmount())
                .status(savedGoals.getMilestones().isStatus())
                .build();
    }

    public MilestonesEntity getMilestonesFromRequest(SavingGoalRequest request) {
        return MilestonesEntity.builder()
                .milestoneName(request.getMilestones().getMilestoneName())
                .amount(request.getMilestones().getAmount())
                .status(request.getMilestones().isStatus())
                .build();
    }

    public SavingGoalDTO convertToDTO(SavingGoalEntity savedEntity) {

     return   SavingGoalDTO.builder()
                .goalId(savedEntity.getGoalId())
                .userId(savedEntity.getUserId())
                .goalName(savedEntity.getGoalName())
                .targetAmount(savedEntity.getTargetAmount())
                .currentAmount(savedEntity.getCurrentAmount())
                .deadline(savedEntity.getDeadline())
                .category(savedEntity.getCategory())
                .milestones(this.milestoneBuilder(savedEntity.getMilestones()))
                .build();

    }

    private ResponseMilestones milestoneBuilder(MilestonesEntity milestones) {
        return ResponseMilestones.builder()
                .milestoneName(milestones.getMilestoneName())
                .amount(milestones.getAmount())
                .status(milestones.isStatus())
                .build();
    }

    public Map<String, Goal> goalBuilder(SavingGoalRequest request) {
        Map<String,Goal> goals = new HashMap<>();
                 Goal.builder()
                .goalName(request.getGoalName())
                .targetAmount(request.getTargetAmount())
                .currentAmount(request.getCurrentAmount())
                .deadline(request.getDeadline())
                .milestones(this.getMilestonesFromRequest(request))
                .build();

                 return goals;

    }
}
