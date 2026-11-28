package com.project.fitness.DTO;

import com.project.fitness.model.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivityResponse
{
    private String id ;
    private String userid;
    private ActivityType type;
    private Map <String , Object> additionalMetrics;
    private Integer caloriesBurned;
    private Integer duration;
    private LocalDateTime startTime;
    private LocalDateTime createdAT;
    private LocalDateTime updatedAT;
}
