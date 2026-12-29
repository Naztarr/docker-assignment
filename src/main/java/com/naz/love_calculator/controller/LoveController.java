package com.naz.love_calculator.controller;

import com.naz.love_calculator.dto.LoveRequest;
import com.naz.love_calculator.dto.LoveResponse;
import com.naz.love_calculator.entity.LoveCalculation;
import com.naz.love_calculator.service.LoveService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/love")
public class LoveController {
    private final LoveService loveService;

    public LoveController(LoveService loveService) {
        this.loveService = loveService;
    }

    @PostMapping("/calculate")
    public LoveResponse calculateLove(
            @RequestBody LoveRequest request) {

        LoveCalculation calculation = loveService.calculateLove(
                request.getFirstName(),
                request.getLastName()
        );
        return new LoveResponse(
                calculation.getId(),
                calculation.getFirstName(),
                calculation.getLastName(),
                calculation.getCompatibility(),
                calculation.getMessage()
        );
    }

    @GetMapping("/history/{id}")
    public LoveResponse getCalculationById(@PathVariable Long id) {

        LoveCalculation calculation =
                loveService.getCalculationById(id);

        return convertToResponse(calculation);
    }

    @GetMapping("/history")
    public List<LoveResponse> getAllCalculations() {

        List<LoveCalculation> calculations =
                loveService.getAllCalculations();

        return calculations.stream()
                .map(this::convertToResponse)
                .toList();
    }

    private LoveResponse convertToResponse(LoveCalculation calculation) {

        return new LoveResponse(
                calculation.getId(),
                calculation.getFirstName(),
                calculation.getLastName(),
                calculation.getCompatibility(),
                calculation.getMessage()
        );
    }
}
