package com.example.careeranalysis.controller;

import com.example.careeranalysis.model.UserProfile;
import com.example.careeranalysis.service.CareerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/career")
public class CareerController {

    private final CareerService careerService;

    public CareerController(CareerService careerService) {
        this.careerService = careerService;
    }

    @PostMapping("/analyze")
    public List<String> analyzeCareer(@RequestBody UserProfile profile) {
        return careerService.suggestCareers(profile);
    }
}
