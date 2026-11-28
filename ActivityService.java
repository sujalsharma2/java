package com.project.fitness.Service;

import com.project.fitness.DTO.ActivityRequest;
import com.project.fitness.DTO.ActivityResponse;
import com.project.fitness.Repository.ActivityRepository;
import com.project.fitness.Repository.UserRepository;
import com.project.fitness.model.Activity;
import com.project.fitness.model.USER;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService
{
    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;


    public ActivityResponse trackActivity(ActivityRequest request)
    {
        USER user = userRepository.findById(request.getUserid())
                .orElseThrow(() -> new RuntimeException(
                        "Invalid user: " + request.getUserid()));
        Activity activity = Activity.builder()
                .user(user)
                .type(request.getType())
                .duration(request.getDuration())
                .CaloriesBurned(request.getCaloriesBurned())
                .startTime(request.getStartTime())
                .additionalMetrics(request.getAdditionalMetrics())
                .build();
        Activity savedActivity = activityRepository.save(activity);
        return mapToResonse(savedActivity);
    }

    private ActivityResponse mapToResonse(Activity savedActivity)
    {
        ActivityResponse response = new ActivityResponse();
        response.setId(savedActivity.getId());
        response.setUserid(savedActivity.getUser().getId());
        response.setType(savedActivity.getType());
        response.setDuration(savedActivity.getDuration());
        response.setCaloriesBurned(savedActivity.getCaloriesBurned());
        response.setStartTime(savedActivity.getStartTime());
        response.setAdditionalMetrics(savedActivity.getAdditionalMetrics());
        response.setCreatedAT(savedActivity.getCreatedAt());
        response.setUpdatedAT(savedActivity.getUpdatedAt());
        return response;

    }

    public List<ActivityResponse> getUserActivities(String userid)
    {
        List<Activity> activityList = activityRepository.findByUserId(userid);
        return activityList.stream()
                .map(this::mapToResonse)
                .collect(Collectors.toList());
    }
}
