package com.fitness.calorietracker;

import com.fitness.calorietracker.Activity;
import com.fitness.calorietracker.ActivityRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ActivityService {

    private final ActivityRepository activityRepository;

    public ActivityService(ActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    public List<Activity> getAllActivities() {
        return activityRepository.findAll();
    }

    public Optional<Activity> getActivityById(Long id) {
        return activityRepository.findById(id);
    }

    public List<Activity> getActivitiesByDate(LocalDate date) {
        return activityRepository.findByDate(date);
    }

    public Activity saveActivity(Activity activity) {
        return activityRepository.save(activity);
    }

    public void deleteActivity(Long id) {
        activityRepository.deleteById(id);
    }

    public double getTotalCaloriesBurned(LocalDate date) {
        return activityRepository.findByDate(date)
                .stream()
                .mapToDouble(Activity::getCaloriesBurned)
                .sum();
    }
}