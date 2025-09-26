
package com.bank;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RecommendationService {

    private final List<RecommendationRuleSet> ruleSets;

    public RecommendationService(List<RecommendationRuleSet> ruleSets) {
        this.ruleSets = ruleSets;
    }

    public List<com.bank.RecommendationDto> getRecommendations(String userId) {
        List<com.bank.RecommendationDto> recommendations = new ArrayList<>();
        for (RecommendationRuleSet ruleSet : ruleSets) {
            recommendations.addAll(ruleSet.checkRecommendation(userId));
        }
        return recommendations;
    }
}
