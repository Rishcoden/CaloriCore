package com.fitness.calorietracker;

import com.fitness.calorietracker.FoodLog;
import com.fitness.calorietracker.FoodLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class FoodLogService {

    private final FoodLogRepository foodLogRepository;

    public FoodLogService(FoodLogRepository foodLogRepository) {
        this.foodLogRepository = foodLogRepository;
    }

    public List<FoodLog> getAllFoodLogs() {
        return foodLogRepository.findAll();
    }

    public Optional<FoodLog> getFoodLogById(Long id) {
        return foodLogRepository.findById(id);
    }

    public List<FoodLog> getFoodLogsByDate(LocalDate date) {
        return foodLogRepository.findByDate(date);
    }

    public FoodLog saveFoodLog(FoodLog foodLog) {
        return foodLogRepository.save(foodLog);
    }

    public void deleteFoodLog(Long id) {
        foodLogRepository.deleteById(id);
    }

    public double getTotalCaloriesConsumed(LocalDate date) {
        return foodLogRepository.findByDate(date)
                .stream()
                .mapToDouble(FoodLog::getCalories)
                .sum();
    }
}