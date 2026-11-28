package com.project.fitness.Service;

import com.project.fitness.DTO.RecommendationRequest;
import com.project.fitness.Repository.ActivityRepository;
import com.project.fitness.Repository.RecommendationRepository;
import com.project.fitness.Repository.UserRepository;
import com.project.fitness.model.Activity;
import com.project.fitness.model.Recommendation;
import com.project.fitness.model.USER;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class RecommendationService
{
    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;
    private final RecommendationRepository recommendationRepository;

    public Recommendation generateRecommendation(RecommendationRequest request)
    {
        USER user = userRepository.findById(request.getUserid())
                .orElseThrow(()-> new RuntimeException("User not Found: " +request.getUserid()));

        Activity activity = activityRepository.findById(request.getActivityid())
                .orElseThrow(()-> new RuntimeException("User not Found: " +request.getActivityid()));

        Recommendation recommendation = Recommendation.builder()
                .user(user)
                .activity(activity)
                .improvements(request.getImprovement())
                .suggestions(request.getSuggestons())
                .safety(request.getSafety())
                .build();

        return recommendationRepository.save(recommendation);
    }

    public List<Recommendation> getUserRecommendation(String userid)
    {
        return recommendationRepository.findByUserId(userid);
    }

    public List<Recommendation> getActivityRecommendation(String activityid)
    {
        return recommendationRepository.findByActivityId(activityid);
    }
}
