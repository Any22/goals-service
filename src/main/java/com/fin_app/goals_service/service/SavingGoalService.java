package com.fin_app.goals_service.service;

import com.fin_app.goals_service.dto.SavingGoalRequest;
import com.fin_app.goals_service.dto.SavingGoalDTO;
import com.fin_app.goals_service.dto.SavingGoalResponse;
import com.fin_app.goals_service.entity.Goal;
import com.fin_app.goals_service.entity.SavingGoalEntity;
import com.fin_app.goals_service.exception.NoDataFoundException;
import com.fin_app.goals_service.mapper.MapperClass;
import com.fin_app.goals_service.repository.SavingGoalsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class SavingGoalService {
    //generates constructor here for repository only, Hence @RequiredArgsConstructor annotation is used here , final is
    // added before the field
    private final SavingGoalsRepository savingGoalsRepository;
    private final MapperClass mapper;

    public SavingGoalDTO addNewGoal(SavingGoalRequest request) {
       SavingGoalEntity newGoal =  SavingGoalEntity.builder()
                                                    .userId(request.getUserId())
                                                    .goals(mapper.goalBuilder(request))
                                                    .build();

       SavingGoalEntity savedGoals = savingGoalsRepository.save(newGoal);

        return mapper.mapToResponse(savedGoals);

    }


    public SavingGoalResponse getGoals(String userId) throws NoDataFoundException {
        List<SavingGoalEntity> goalEntities = savingGoalsRepository.findByUserId(userId);

        if (goalEntities == null || goalEntities.isEmpty()) {
            throw new NoDataFoundException("No goals found for userId: " + userId);
        }

        List<SavingGoalDTO> goalDTOs = goalEntities.stream()
                .map(mapper::convertToDTO)
                .collect(Collectors.toList());

        log.info("Fetched {} goals for userId {}", goalDTOs.size(), userId);

        return SavingGoalResponse.builder()
                .goals(goalDTOs)
                .build();
    }

}
