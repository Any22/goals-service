package com.fin_app.goals_service.controller;

import com.fin_app.goals_service.dto.SavingGoalRequest;
import com.fin_app.goals_service.dto.SavingGoalDTO;
import com.fin_app.goals_service.dto.SavingGoalResponse;
import com.fin_app.goals_service.service.SavingGoalService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@Slf4j
@AllArgsConstructor
@RestController
@RequestMapping("v1/api/goals")
public class SavingGoalController {
    private SavingGoalService savingGoalService;

    @PostMapping(value="/add-goal")
    public ResponseEntity<SavingGoalDTO> addGoals (@RequestBody SavingGoalRequest request){
        try{
            SavingGoalDTO response = savingGoalService.addNewGoal(request);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @GetMapping(value="/fetch-goal/{userId}")
    public ResponseEntity<SavingGoalResponse> getTheGoal (@PathVariable  String userId){
        try{
            SavingGoalResponse responses = savingGoalService.getGoals(userId);
            return new ResponseEntity<>(responses, HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
