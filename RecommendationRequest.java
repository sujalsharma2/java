package com.project.fitness.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationRequest
{
    private String userid;
    private String activityid;
    private List<String> improvement;
    private List<String> suggestons;
    private List<String> safety;

}
