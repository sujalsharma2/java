package com.project.fitness.Controller;

import com.project.fitness.DTO.RecommendationRequest;
import com.project.fitness.Service.RecommendationService;
import com.project.fitness.model.Recommendation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
@RequiredArgsConstructor
public class RecommendationController
{
    private final RecommendationService recommendationService;
    @PostMapping("/generate")
    public ResponseEntity<Recommendation> generateRecommendation( @RequestBody RecommendationRequest request)
    {
        Recommendation recommendation = recommendationService.generateRecommendation(request);
          return ResponseEntity.ok(recommendation);
    }

    @GetMapping("/user/{userid}")
    public ResponseEntity<List<Recommendation>> getUSERRecommendation(@PathVariable String userid)
    {
        List<Recommendation> recommendationList = recommendationService.getUserRecommendation(userid);
        return ResponseEntity.ok(recommendationList);
    }

    @GetMapping("/activity/{activityid}")
    public ResponseEntity<List<Recommendation>> getActivityRecommendation(@PathVariable String activityid)
    {
        List<Recommendation> recommendationList = recommendationService.getActivityRecommendation(activityid);
        return ResponseEntity.ok(recommendationList);
    }
}
