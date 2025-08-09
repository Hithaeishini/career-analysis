package com.example.careeranalysis.service;

import com.example.careeranalysis.model.UserProfile;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CareerService {

    public List<String> suggestCareers(UserProfile profile) {
        List<String> careers = new ArrayList<>();

        if (profile.getSkills().contains("Java") && profile.getPersonalityTraits().contains("analytical")) {
            careers.add("Software Engineer");
        }
        if (profile.getPersonalityTraits().contains("creative") && profile.getInterests().contains("design")) {
            careers.add("UX Designer");
        }
        if (profile.getSkills().contains("data analysis")) {
            careers.add("Data Analyst");
        }
        if (profile.getPersonalityTraits().contains("empathetic") && profile.getInterests().contains("helping people")) {
            careers.add("Counselor");
        }

        if (careers.isEmpty()) {
            careers.add("Career Counselor Recommended for Detailed Analysis");
        }

        return careers;
    }
}
