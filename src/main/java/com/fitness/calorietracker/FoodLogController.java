package com.fitness.calorietracker;

import com.fitness.calorietracker.FoodLog;
import com.fitness.calorietracker.FoodLogService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/food")
public class FoodLogController {

    private final FoodLogService foodLogService;

    public FoodLogController(FoodLogService foodLogService) {
        this.foodLogService = foodLogService;
    }

    @GetMapping
    public List<FoodLog> getAllFoodLogs() {
        return foodLogService.getAllFoodLogs();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodLog> getFoodLogById(@PathVariable Long id) {
        return foodLogService.getFoodLogById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-date")
    public List<FoodLog> getFoodLogsByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return foodLogService.getFoodLogsByDate(date);
    }


    @PostMapping
    public FoodLog createFoodLog(@RequestBody FoodLog foodLog) {
        return foodLogService.saveFoodLog(foodLog);
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFoodLog(@PathVariable Long id) {
        foodLogService.deleteFoodLog(id);
        return ResponseEntity.noContent().build();
    }
}