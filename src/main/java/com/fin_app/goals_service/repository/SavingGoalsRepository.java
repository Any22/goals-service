package com.fin_app.goals_service.repository;

import com.fin_app.goals_service.entity.SavingGoalEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SavingGoalsRepository extends MongoRepository<SavingGoalEntity,String> {
    List<SavingGoalEntity> findByUserId(String userId);

}
