package com.example.careeranalysis.model;

import java.util.List;

public class UserProfile {
    private List<String> personalityTraits;
    private List<String> skills;
    private List<String> interests;

    public List<String> getPersonalityTraits() { return personalityTraits; }
    public void setPersonalityTraits(List<String> personalityTraits) { this.personalityTraits = personalityTraits; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }

    public List<String> getInterests() { return interests; }
    public void setInterests(List<String> interests) { this.interests = interests; }
}
